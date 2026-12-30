package dev.hachifridge.hachidroid.client.astraea

import dev.hachifridge.hachidroid.R
import dev.hachifridge.hachidroid.client.tracen.TracenLibrarySafeguard
import dev.hachifridge.hachidroid.core.NativeLibAlignment
import java.io.BufferedInputStream
import java.io.File
import java.io.InputStream

/**
 * Validates DaringTact (`libdaringtact.so`) candidates for Astraea mode:
 * checks ELF64 little-endian ARM64 headers, 16 KB page alignment when running on a
 * 16 KB device, rejects stock game libraries, and extracts the optional
 * `DARINGTACT_VERSION:` marker when present.
 */
object AstraeaLibrarySafeguard {
    private val ELF_MAGIC = byteArrayOf(0x7F, 'E'.code.toByte(), 'L'.code.toByte(), 'F'.code.toByte())
    private const val ELF_CLASS_64: Byte = 2
    private const val ELF_DATA_LSB: Byte = 1
    private const val EM_AARCH64: Int = 183 // 0x00B7

    private val MARKER_PREFIX = "DARINGTACT_VERSION:".toByteArray(Charsets.US_ASCII)
    private val VERSION_REGEX = Regex("^(v[0-9]+\\.[0-9]+\\.[0-9]+(?:-[a-fA-F0-9]{7,12})?(?:-dirty)?)")

    private val REJECTED_STOCK_LIBS = setOf("libil2cpp.so", "libnative.so", "libunity.so", "libmain.so")

    fun validateModLibraryFile(file: File): TracenLibrarySafeguard.ValidationResult {
        if (!file.exists() || !file.isFile) {
            return TracenLibrarySafeguard.ValidationResult.Error(R.string.lib_guard_file_missing, listOf(file.path))
        }
        return file.inputStream().use { validateModLibrary(it, file.name) }
    }

    fun validateModLibrary(inputStream: InputStream, candidateName: String = ""): TracenLibrarySafeguard.ValidationResult {
        return try {
            BufferedInputStream(inputStream).use { stream ->
                stream.mark(NativeLibAlignment.HEADER_PROBE_BYTES)
                val probe = ByteArray(NativeLibAlignment.HEADER_PROBE_BYTES)
                var bytesRead = 0
                while (bytesRead < probe.size) {
                    val read = stream.read(probe, bytesRead, probe.size - bytesRead)
                    if (read == -1) break
                    bytesRead += read
                }
                if (bytesRead < 64) {
                    return TracenLibrarySafeguard.ValidationResult.Error(R.string.lib_guard_too_small)
                }
                for (i in 0 until 4) {
                    if (probe[i] != ELF_MAGIC[i]) {
                        return TracenLibrarySafeguard.ValidationResult.Error(R.string.lib_guard_not_elf)
                    }
                }
                if (probe[4] != ELF_CLASS_64) {
                    return TracenLibrarySafeguard.ValidationResult.Error(R.string.lib_guard_not_64_bit)
                }
                if (probe[5] != ELF_DATA_LSB) {
                    return TracenLibrarySafeguard.ValidationResult.Error(R.string.lib_guard_big_endian)
                }
                val machine = (probe[18].toInt() and 0xFF) or ((probe[19].toInt() and 0xFF) shl 8)
                if (machine != EM_AARCH64) {
                    return TracenLibrarySafeguard.ValidationResult.Error(R.string.lib_guard_wrong_machine)
                }

                val probeBytes = if (bytesRead == probe.size) probe else probe.copyOf(bytesRead)
                val alignment = NativeLibAlignment.inspect(probeBytes)
                if (NativeLibAlignment.isDevice16KbPage && alignment != null && !alignment.is16KbCompatible) {
                    return TracenLibrarySafeguard.ValidationResult.Error(
                        R.string.lib_guard_not_16kb_aligned,
                        listOf(alignment.maxLoadAlignment)
                    )
                }

                val lowerName = candidateName.lowercase()
                if (REJECTED_STOCK_LIBS.any { lowerName.endsWith(it) }) {
                    return TracenLibrarySafeguard.ValidationResult.Error(
                        R.string.lib_guard_stock_library,
                        listOf(candidateName),
                        isPluginOrOtherType = true
                    )
                }

                stream.reset()
                val version = scanForMarker(stream).orEmpty()
                TracenLibrarySafeguard.ValidationResult.Valid(
                    version = version,
                    is16KbCompatible = alignment?.is16KbCompatible
                )
            }
        } catch (e: Exception) {
            TracenLibrarySafeguard.ValidationResult.Error(
                R.string.lib_guard_inspect_failed,
                listOf(e.message ?: e.javaClass.simpleName)
            )
        }
    }

    private fun scanForMarker(stream: BufferedInputStream): String? {
        var idx = 0
        var scanned = 0
        val maxScan = 16 * 1024 * 1024
        var b: Int = -1
        while (scanned < maxScan && stream.read().also { b = it } != -1) {
            scanned++
            val byte = b.toByte()
            if (byte == MARKER_PREFIX[idx]) {
                idx++
                if (idx == MARKER_PREFIX.size) {
                    val sb = StringBuilder()
                    for (i in 0 until 64) {
                        val next = stream.read()
                        if (next == -1 || next == 0 || next < 32 || next > 126) break
                        sb.append(next.toChar())
                    }
                    val tail = sb.toString()
                    scanned += tail.length
                    val match = VERSION_REGEX.find(tail)
                    if (match != null) return match.groupValues[1]
                    idx = 0
                }
            } else {
                idx = if (byte == MARKER_PREFIX[0]) 1 else 0
            }
        }
        return null
    }
}
