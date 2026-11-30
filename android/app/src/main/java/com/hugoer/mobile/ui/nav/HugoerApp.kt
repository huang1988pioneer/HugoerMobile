package com.hugoer.mobile.ui.nav

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import com.hugoer.mobile.R
import androidx.compose.material.icons.automirrored.filled.Article
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.style.TextOverflow
import com.hugoer.mobile.AppTab
import com.hugoer.mobile.AppUiState
import com.hugoer.mobile.AppViewModel
import com.hugoer.mobile.ui.config.ConfigScreen
import com.hugoer.mobile.ui.content.ContentScreen
import com.hugoer.mobile.ui.content.EditorScreen
import com.hugoer.mobile.ui.github.GithubScreen
import com.hugoer.mobile.ui.settings.SettingsScreen
import com.hugoer.mobile.ui.sites.ConnectScreen
import com.hugoer.mobile.ui.sites.SitesScreen
import com.hugoer.mobile.ui.themes.ThemesScreen

@Composable
internal fun HugoerApp(viewModel: AppViewModel) {
    val state by viewModel.state.collectAsState()
    var settingsOpen by rememberSaveable { mutableStateOf(false) }
    var connectOpen by rememberSaveable { mutableStateOf(false) }
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(state.error, state.status) {
        val message = state.error ?: state.status
        if (!message.isNullOrBlank()) {
            snackbarHostState.showSnackbar(message)
            viewModel.clearMessage()
        }
    }

    BackHandler(enabled = settingsOpen || connectOpen || state.editor != null) {
        when {
            settingsOpen -> settingsOpen = false
            connectOpen -> connectOpen = false
            else -> viewModel.closeEditor()
        }
    }
    when {
        settingsOpen -> SettingsScreen(state, viewModel, onBack = { settingsOpen = false })
        connectOpen -> ConnectScreen(state, viewModel, onBack = { connectOpen = false })
        state.editor != null -> EditorScreen(state.editor!!, state, viewModel, onBack = viewModel::closeEditor)
        else -> MainShell(
            state,
            viewModel,
            onSettings = { settingsOpen = true },
            onConnect = { connectOpen = true },
            snackbarHostState
        )
    }
}

@Composable
private fun MainShell(
    state: AppUiState,
    vm: AppViewModel,
    onSettings: () -> Unit,
    onConnect: () -> Unit,
    snackbarHostState: SnackbarHostState
) {
    val activeSite = state.sites.firstOrNull { it.id == state.activeSiteId }
    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            Surface(color = MaterialTheme.colorScheme.surface) {
                Row(
                    Modifier
                        .fillMaxWidth()
                        .windowInsetsPadding(WindowInsets.statusBars)
                        .padding(start = 20.dp, end = 4.dp, top = 10.dp, bottom = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painterResource(R.drawable.ic_launcher_foreground), null,
                        Modifier.size(44.dp).clip(RoundedCornerShape(12.dp)).background(Color(0xFF173E35))
                    )
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) {
                        val home = state.selectedTab == AppTab.SITES
                        Text(
                            if (home) "Hugoer" else state.selectedTab.label,
                            style = MaterialTheme.typography.headlineMedium,
                            fontFamily = if (home) FontFamily.Serif else FontFamily.Default,
                            fontWeight = FontWeight.SemiBold
                        )
                        if (!home && activeSite != null) {
                            Text(activeSite.fullName, style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1,
                                overflow = TextOverflow.Ellipsis)
                        }
                    }
                    IconButton(onClick = onSettings) { Icon(Icons.Default.Settings, "設定") }
                }
            }
        },
        bottomBar = {
            NavigationBar(containerColor = MaterialTheme.colorScheme.surfaceContainer) {
                AppTab.entries.forEach { tab ->
                    NavigationBarItem(
                        selected = state.selectedTab == tab,
                        onClick = { vm.selectTab(tab) },
                        icon = { Icon(tabIcon(tab), contentDescription = tab.label) },
                        label = { Text(tab.label) }
                    )
                }
            }
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->
        Box(Modifier.fillMaxSize().padding(padding)) {
            when (state.selectedTab) {
                AppTab.SITES -> SitesScreen(state, vm, onConnect)
                AppTab.CONFIG -> ConfigScreen(state, vm, onConnect)
                AppTab.THEMES -> ThemesScreen(state, vm, onConnect)
                AppTab.CONTENT -> ContentScreen(state, vm, onConnect)
                AppTab.GITHUB -> GithubScreen(state, vm, onConnect)
            }
            if (state.busy) LinearProgressIndicator(Modifier.fillMaxWidth().align(Alignment.TopCenter))
        }
    }
}

private fun tabIcon(tab: AppTab) = when (tab) {
    AppTab.SITES -> Icons.Default.Cloud
    AppTab.CONFIG -> Icons.Default.Tune
    AppTab.THEMES -> Icons.Default.Palette
    AppTab.CONTENT -> Icons.AutoMirrored.Filled.Article
    AppTab.GITHUB -> Icons.Default.Code
}
