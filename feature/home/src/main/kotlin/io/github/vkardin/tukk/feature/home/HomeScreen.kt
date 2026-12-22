package io.github.vkardin.tukk.feature.home

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import io.github.vkardin.tukk.core.model.TriggerConfig
import io.github.vkardin.tukk.core.model.TriggerKind
import io.github.vkardin.tukk.core.ui.Ember
import io.github.vkardin.tukk.core.ui.GestureIcon
import io.github.vkardin.tukk.core.ui.R
import io.github.vkardin.tukk.core.ui.hint
import io.github.vkardin.tukk.core.ui.rememberResumeCount
import io.github.vkardin.tukk.core.ui.title

@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun HomeScreen(
    onToggleService: (Boolean) -> Unit,
    onEdit: (TriggerKind) -> Unit,
    onEmberLongPress: () -> Unit,
    viewModel: HomeViewModel = hiltViewModel(),
) {
    val triggers by viewModel.triggers.collectAsStateWithLifecycle()
    val running by viewModel.running.collectAsStateWithLifecycle()
    val pulse by viewModel.pulse.collectAsStateWithLifecycle()
    val failure by viewModel.failure.collectAsStateWithLifecycle()
    val sos by viewModel.sos.collectAsStateWithLifecycle()
    var showAdd by rememberSaveable { mutableStateOf(false) }
    // Access granted in system settings changes readiness, so recheck on return.
    rememberResumeCount()
    val colors = MaterialTheme.colorScheme
    val added = triggers.filter { it.added }

    val edge = Modifier.padding(horizontal = 24.dp)
    LazyColumn(Modifier.widthIn(max = 600.dp).fillMaxWidth(), contentPadding = PaddingValues(top = 16.dp, bottom = 32.dp)) {
        item {
            Row(edge.padding(bottom = 16.dp), verticalAlignment = Alignment.CenterVertically) {
                Ember(
                    pulse, running,
                    Modifier.size(36.dp).combinedClickable(onClick = {}, onLongClick = onEmberLongPress),
                )
                Spacer(Modifier.width(10.dp))
                Text("tukk", style = MaterialTheme.typography.headlineMedium)
            }
        }
        item {
            val shake = triggers.firstOrNull { it.kind == TriggerKind.SHAKE }
            Hearth(
                running = running, pulse = pulse, threshold = shake?.threshold ?: TriggerConfig.DEFAULT_THRESHOLD,
                enabled = added.count { it.enabled }, total = added.size, onToggle = onToggleService,
            )
        }
        if (sos) item {
            Button(viewModel::stopSos, edge.padding(top = 16.dp).fillMaxWidth().heightIn(min = 56.dp), shape = MaterialTheme.shapes.small) {
                Text(stringResource(R.string.stop_sos))
            }
        }
        if (failure) item {
            Text(stringResource(R.string.action_failed), edge.padding(top = 16.dp), color = colors.error)
        }
        item {
            Text(stringResource(R.string.my_gestures), edge.padding(top = 28.dp, bottom = 4.dp), style = MaterialTheme.typography.titleLarge)
        }
        items(added, key = { it.kind.name }) { config ->
            val available = viewModel.isAvailable(config.kind)
            val label = stringResource(config.kind.title)
            Row(
                Modifier.fillMaxWidth().clickable { onEdit(config.kind) }.padding(horizontal = 24.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                GestureIcon(config.kind)
                Spacer(Modifier.width(16.dp))
                Column(Modifier.weight(1f)) {
                    Text(label, style = MaterialTheme.typography.titleMedium)
                    Spacer(Modifier.height(2.dp))
                    Text(
                        stringResource(if (available) config.action.title else R.string.unsupported),
                        color = if (available && config.enabled) colors.primary else colors.onSurfaceVariant,
                        style = MaterialTheme.typography.bodyLarge,
                    )
                }
                Switch(
                    checked = config.enabled, enabled = available,
                    onCheckedChange = {
                        // A gesture that still lacks access or an app opens its editor instead.
                        if (it && !viewModel.isReady(config)) onEdit(config.kind) else viewModel.setEnabled(config, it)
                    },
                    modifier = Modifier.semantics { contentDescription = label },
                )
            }
            HorizontalDivider(edge, color = colors.outlineVariant)
        }
        if (added.size < triggers.size) item {
            Button(
                onClick = { showAdd = true }, shape = MaterialTheme.shapes.small,
                modifier = edge.padding(top = 24.dp).fillMaxWidth().heightIn(min = 56.dp),
            ) { Text(stringResource(R.string.add_gesture)) }
        }
    }

    if (showAdd) {
        ModalBottomSheet(onDismissRequest = { showAdd = false }) {
            LazyColumn(contentPadding = PaddingValues(start = 24.dp, end = 24.dp, bottom = 32.dp)) {
                item {
                    Text(stringResource(R.string.choose_gesture), style = MaterialTheme.typography.titleLarge)
                    Spacer(Modifier.height(16.dp))
                }
                items(triggers.filter { !it.added }, key = { it.kind.name }) { config ->
                    val available = viewModel.isAvailable(config.kind)
                    ListItem(
                        colors = ListItemDefaults.colors(containerColor = Color.Transparent),
                        headlineContent = { Text(stringResource(config.kind.title)) },
                        supportingContent = { Text(stringResource(if (available) config.kind.hint else R.string.unsupported)) },
                        leadingContent = { GestureIcon(config.kind) },
                        modifier = Modifier.clickable(enabled = available) {
                            viewModel.add(config)
                            showAdd = false
                            onEdit(config.kind)
                        },
                    )
                }
            }
        }
    }
}
