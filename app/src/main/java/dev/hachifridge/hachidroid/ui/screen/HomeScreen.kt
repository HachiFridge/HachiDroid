package dev.hachifridge.hachidroid.ui.screen

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import dev.hachifridge.hachidroid.BuildConfig
import dev.hachifridge.hachidroid.MainActivity
import dev.hachifridge.hachidroid.MainViewModel
import dev.hachifridge.hachidroid.R
import dev.hachifridge.hachidroid.patcher.tracen.TracenUninstallPatcher
import dev.hachifridge.hachidroid.shizuku.ShizukuState
import dev.hachifridge.hachidroid.ui.component.client.ClientTilesRow
import dev.hachifridge.hachidroid.ui.component.BottomBarScrollSpacer
import dev.hachifridge.hachidroid.ui.component.ConnectedGroupGap
import dev.hachifridge.hachidroid.ui.component.ConnectedShapes
import dev.hachifridge.hachidroid.ui.component.GameHeroCard
import dev.hachifridge.hachidroid.ui.component.SimpleOkCancelDialog
import dev.hachifridge.hachidroid.ui.component.TopBar
import dev.hachifridge.hachidroid.ui.component.rememberTopBarScrollBehavior
import dev.hachifridge.hachidroid.ui.navigation.Navigator
import dev.hachifridge.hachidroid.ui.patcher.PatcherLauncher
import dev.hachifridge.hachidroid.ui.patcher.PatchingStudioCard

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.lifecycle.compose.LocalLifecycleOwner
import dev.hachifridge.hachidroid.ui.navigation.Destination
import dev.hachifridge.hachidroid.utils.safeNavigate

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    navigator: Navigator,
    viewModel: HomeViewModel = viewModel()
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val mainViewModel: MainViewModel = viewModel(context as MainActivity)
    var showUninstallConfirm by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        viewModel.refreshStatus(context)
    }

    val scrollBehavior = rememberTopBarScrollBehavior()

    if (showUninstallConfirm) {
        SimpleOkCancelDialog(
            title = stringResource(R.string.uninstall_hachimi),
            onClose = { ok ->
                showUninstallConfirm = false
                if (ok) {
                    PatcherLauncher.launch(navigator, TracenUninstallPatcher())
                }
            }
        ) {
            Text(stringResource(R.string.uninstall_confirm))
        }
    }

    Scaffold(
        topBar = {
            TopBar(
                title = stringResource(R.string.app_name),
                badge = "v${BuildConfig.VERSION_NAME}",
                scrollBehavior = scrollBehavior,
                actions = {
                    IconButton(
                        onClick = {
                            safeNavigate(lifecycleOwner) {
                                navigator.navigate(Destination.Settings)
                            }
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Settings,
                            contentDescription = stringResource(R.string.settings)
                        )
                    }
                    IconButton(
                        onClick = {
                            safeNavigate(lifecycleOwner) {
                                navigator.navigate(Destination.About)
                            }
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Info,
                            contentDescription = stringResource(R.string.about)
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        val packageInfo by viewModel.packageInfo.collectAsState()
        val plugins by viewModel.plugins.collectAsState()
        val libraries by viewModel.libraries.collectAsState()

        BoxWithConstraints(
            modifier = Modifier
                .fillMaxWidth()
                .padding(innerPadding)
        ) {
            val isWide = maxWidth >= 600.dp
            val spatialSpec = MaterialTheme.motionScheme.defaultSpatialSpec<Float>()
            val effectsSpec = MaterialTheme.motionScheme.fastEffectsSpec<Float>()

            AnimatedContent(
                targetState = isWide,
                transitionSpec = {
                    (fadeIn(effectsSpec) + scaleIn(
                        initialScale = 0.97f,
                        animationSpec = spatialSpec
                    )) togetherWith (fadeOut(effectsSpec) + scaleOut(
                        targetScale = 0.97f,
                        animationSpec = spatialSpec
                    ))
                },
                label = "homeLayoutMode"
            ) { wide ->
                if (wide) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .nestedScroll(scrollBehavior.nestedScrollConnection)
                            .verticalScroll(rememberScrollState()),
                        contentAlignment = Alignment.TopCenter
                    ) {
                        Column(
                            modifier = Modifier
                                .widthIn(max = 1120.dp)
                                .fillMaxWidth()
                                .padding(start = 16.dp, end = 16.dp, top = 4.dp)
                                .animateContentSize(animationSpec = MaterialTheme.motionScheme.defaultSpatialSpec())
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(12.dp),
                                verticalAlignment = Alignment.Top
                            ) {
                                Column(
                                    modifier = Modifier
                                        .weight(0.45f)
                                        .animateContentSize(animationSpec = MaterialTheme.motionScheme.defaultSpatialSpec()),
                                    verticalArrangement = Arrangement.spacedBy(ConnectedGroupGap)
                                ) {
                                    GameHeroCard(
                                        navigator = navigator,
                                        client = viewModel.client,
                                        onClientChange = { viewModel.setClient(context, it) },
                                        packageInfo = packageInfo,
                                        pluginCount = plugins.size,
                                        shizukuAvailable = ShizukuState.isAvailable.value,
                                        rootAvailable = mainViewModel.isRooted.value,
                                        rootInitialized = mainViewModel.rootInitialized.value,
                                        onUninstallRequest = { showUninstallConfirm = true },
                                        profile = viewModel.profile,
                                        installedProfiles = viewModel.installedProfiles,
                                        hasMultipleProfiles = viewModel.hasMultipleProfiles,
                                        onProfileChange = { viewModel.setProfile(context, it) }
                                    )

                                    ClientTilesRow(
                                        viewModel = viewModel,
                                        client = viewModel.client,
                                        libraries = libraries
                                    )
                                }

                                PatchingStudioCard(
                                    navigator = navigator,
                                    client = viewModel.client,
                                    homeViewModel = viewModel,
                                    profile = viewModel.profile,
                                    libraries = libraries,
                                    shape = ConnectedShapes.Card.single,
                                    modifier = Modifier.weight(0.55f)
                                )
                            }

                            BottomBarScrollSpacer()
                        }
                    }
                } else {
                    Column(
                        modifier = Modifier
                            .nestedScroll(scrollBehavior.nestedScrollConnection)
                            .padding(start = 16.dp, end = 16.dp, top = 4.dp)
                            .verticalScroll(rememberScrollState())
                            .animateContentSize(animationSpec = MaterialTheme.motionScheme.defaultSpatialSpec()),
                        verticalArrangement = Arrangement.spacedBy(ConnectedGroupGap)
                    ) {
                        // 1. Dynamic Game Hero Canvas: Game identity, status telemetry, and launch/uninstall actions
                        GameHeroCard(
                            navigator = navigator,
                            client = viewModel.client,
                            onClientChange = { viewModel.setClient(context, it) },
                            packageInfo = packageInfo,
                            pluginCount = plugins.size,
                            shizukuAvailable = ShizukuState.isAvailable.value,
                            rootAvailable = mainViewModel.isRooted.value,
                            rootInitialized = mainViewModel.rootInitialized.value,
                            onUninstallRequest = { showUninstallConfirm = true },
                            profile = viewModel.profile,
                            installedProfiles = viewModel.installedProfiles,
                            hasMultipleProfiles = viewModel.hasMultipleProfiles,
                            onProfileChange = { viewModel.setProfile(context, it) }
                        )

                        // 2. Modern Patching Studio: segmented target source, smart method selector, file
                        // drop-zone and the native-library gate.
                        PatchingStudioCard(
                            navigator = navigator,
                            client = viewModel.client,
                            homeViewModel = viewModel,
                            profile = viewModel.profile,
                            libraries = libraries
                        )

                        // 3. Client tiles: where the mod comes from, plus Tracen's plugin list.
                        ClientTilesRow(viewModel = viewModel, client = viewModel.client, libraries = libraries)

                        BottomBarScrollSpacer()
                    }
                }
            }
        }
    }
}
