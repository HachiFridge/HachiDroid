package dev.hachifridge.hachidroid

import android.app.Application
import dev.hachifridge.hachidroid.core.migrateLegacyHachimiRepo
import dev.hachifridge.hachidroid.patcher.LegacyInstallCleanup
import dev.hachifridge.hachidroid.shizuku.ShizukuState
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

class HachiDroidApplication : Application() {
    private val appScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    override fun onCreate() {
        super.onCreate()
        ShizukuState.init()
        LegacyInstallCleanup.register(this)
        appScope.launch {
            migrateLegacyHachimiRepo()
        }
    }
}
