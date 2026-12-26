package dev.hachifridge.hachidroid.ui.screen

import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import dev.hachifridge.hachidroid.R
import dev.hachifridge.hachidroid.ui.component.BooleanOption
import dev.hachifridge.hachidroid.ui.component.BottomBarScrollSpacer
import dev.hachifridge.hachidroid.ui.component.ConnectedShapes
import dev.hachifridge.hachidroid.ui.component.OptionBase
import dev.hachifridge.hachidroid.ui.component.OptionGroup
import dev.hachifridge.hachidroid.ui.component.StringOption
import dev.hachifridge.hachidroid.ui.component.TopBar
import dev.hachifridge.hachidroid.ui.component.rememberTopBarScrollBehavior
import dev.hachifridge.hachidroid.utils.ksFile
import dev.hachifridge.hachidroid.utils.showToast

import dev.hachifridge.hachidroid.ui.component.BackButton
import dev.hachifridge.hachidroid.ui.navigation.Navigator

@Composable
fun SettingsScreen(
    navigator: Navigator,
    viewModel: SettingsViewModel = viewModel()
) {
    val context = LocalContext.current

    val exportKsLauncher = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("*/*")) { uri ->
        if (uri == null) return@rememberLauncherForActivityResult
        viewModel.exportKeystore(context, uri)
    }

    val importKsLauncher = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri == null) return@rememberLauncherForActivityResult
        viewModel.importKeystore(context, uri)
    }

    LaunchedEffect(viewModel.hachimiLibsVersion) {
        if (!viewModel.configRead) return@LaunchedEffect
        viewModel.saveHachimiLibsVersion(context, viewModel.hachimiLibsVersion)
    }

    LaunchedEffect(Unit) {
        viewModel.loadConfig(context)
    }

    val scrollBehavior = rememberTopBarScrollBehavior()
    // Read strings during composition so the click handlers get configuration-aware values.
    val noKeystoreToExport = stringResource(R.string.no_keystore_to_export)

    Scaffold(
        topBar = {
            TopBar(
                title = stringResource(R.string.settings),
                navigationIcon = { BackButton(navigator) },
                scrollBehavior = scrollBehavior
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(innerPadding)
                .nestedScroll(scrollBehavior.nestedScrollConnection)
                .verticalScroll(rememberScrollState()),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier
                    .widthIn(max = 760.dp)
                    .fillMaxWidth()
                    .padding(start = 16.dp, end = 16.dp, top = 4.dp),
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                if (!viewModel.configRead) return@Column

            OptionGroup(stringResource(R.string.settings_group_appearance), connected = true) {
                BooleanOption(
                    title = stringResource(R.string.follow_wallpaper_colors),
                    desc = stringResource(R.string.follow_wallpaper_colors_desc),
                    value = viewModel.dynamicColor,
                    onCheckedChange = { viewModel.updateDynamicColor(context, it) },
                    showDivider = false,
                    shape = ConnectedShapes.Card.single
                )
            }

            OptionGroup(stringResource(R.string.settings_group_updates), connected = true) {
                BooleanOption(
                    title = stringResource(R.string.check_for_updates),
                    desc = stringResource(R.string.check_for_updates_desc),
                    value = viewModel.checkForUpdates,
                    onCheckedChange = { viewModel.updateCheckForUpdates(context, it) },
                    showDivider = false,
                    shape = ConnectedShapes.Card.top
                )
                // One repo field for the one mod source; which runtime it feeds follows the
                // active client, not a second setting.
                StringOption(
                    title = stringResource(
                        R.string.mod_repo,
                        stringResource(viewModel.client.labelRes)
                    ),
                    value = viewModel.modRepo,
                    placeholder = "owner/repo",
                    onValueChange = { viewModel.updateModRepo(context, it) },
                    showDivider = false,
                    shape = ConnectedShapes.Card.bottom
                )
            }

            OptionGroup(stringResource(R.string.settings_group_patching), connected = true) {
                BooleanOption(
                    title = stringResource(R.string.merge_apks),
                    desc = stringResource(R.string.merge_apks_desc),
                    value = viewModel.mergeApks,
                    onCheckedChange = { viewModel.updateMergeApks(context, it) },
                    showDivider = false,
                    shape = ConnectedShapes.Card.top
                )
                BooleanOption(
                    title = stringResource(R.string.export_internal_data_provider),
                    desc = stringResource(R.string.export_internal_data_provider_desc),
                    value = viewModel.exportInternalDataProvider,
                    onCheckedChange = { viewModel.updateExportInternalDataProvider(context, it) },
                    showDivider = false,
                    shape = ConnectedShapes.Card.middle
                )
                BooleanOption(
                    title = stringResource(R.string.use_internal_files_dir),
                    desc = stringResource(R.string.use_internal_files_dir_desc),
                    value = viewModel.useInternalFilesDir,
                    onCheckedChange = { viewModel.updateUseInternalFilesDir(context, it) },
                    showDivider = false,
                    shape = ConnectedShapes.Card.bottom
                )
            }

            OptionGroup(stringResource(R.string.settings_group_signing), connected = true) {
                OptionBase(
                    title = stringResource(R.string.export_signing_key),
                    desc = stringResource(R.string.export_signing_key_desc),
                    showDivider = false,
                    shape = ConnectedShapes.Card.top,
                    onClick = {
                        if (context.ksFile.exists()) {
                            exportKsLauncher.launch("HachiDroid-Key.bks")
                        } else {
                            context.showToast(
                                noKeystoreToExport,
                                Toast.LENGTH_SHORT
                            )
                        }
                    }
                ) {}
                OptionBase(
                    title = stringResource(R.string.import_signing_key),
                    desc = stringResource(R.string.import_signing_key_desc),
                    showDivider = false,
                    shape = ConnectedShapes.Card.bottom,
                    onClick = {
                        importKsLauncher.launch(arrayOf("*/*"))
                    }
                ) {}
            }

            BottomBarScrollSpacer()
            }
        }
    }
}
