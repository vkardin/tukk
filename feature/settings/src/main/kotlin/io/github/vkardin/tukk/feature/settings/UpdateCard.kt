package io.github.vkardin.tukk.feature.settings

import android.content.Intent
import android.net.Uri
import android.provider.Settings
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import io.github.vkardin.tukk.core.data.UpdateState
import io.github.vkardin.tukk.core.ui.R
import io.github.vkardin.tukk.core.ui.SettingsCard
import io.github.vkardin.tukk.core.ui.ToggleRow
import io.github.vkardin.tukk.core.ui.startSettings

/** Updates from the project's releases: check, download with progress, hand over to the system installer. */
@Composable
internal fun UpdateCard(viewModel: SettingsViewModel) {
    val updater = viewModel.updater
    SettingsCard {
        if (!updater.supported) {
            Text(stringResource(R.string.update_store))
            return@SettingsCard
        }
        val context = LocalContext.current
        val auto by updater.auto.collectAsStateWithLifecycle()
        val state by updater.state.collectAsStateWithLifecycle()
        ToggleRow(R.string.update_auto, auto, onChange = updater::setAuto)
        Text(stringResource(R.string.update_auto_hint), style = MaterialTheme.typography.bodySmall)
        val text = when (val u = state) {
            UpdateState.Idle -> null
            UpdateState.Checking -> stringResource(R.string.update_checking)
            UpdateState.UpToDate -> stringResource(R.string.update_up_to_date)
            is UpdateState.Available -> stringResource(R.string.update_available, u.version)
            is UpdateState.Downloading -> stringResource(R.string.update_downloading, u.version, (u.progress * 100).toInt())
            is UpdateState.NeedsPermission -> stringResource(R.string.update_permission)
            is UpdateState.Installing -> stringResource(R.string.update_installing, u.version)
            is UpdateState.Failed -> stringResource(R.string.update_failed, u.reason)
        }
        if (text != null) {
            Text(text, color = if (state is UpdateState.Failed) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurface)
        }
        (state as? UpdateState.Downloading)?.let { LinearProgressIndicator(progress = { it.progress }, modifier = Modifier.fillMaxWidth()) }
        when (state) {
            UpdateState.Checking, is UpdateState.Downloading, is UpdateState.Installing -> Unit
            is UpdateState.Available -> Action(R.string.update_install, viewModel::installUpdate)
            is UpdateState.NeedsPermission -> {
                Action(R.string.update_permission_button) {
                    context.startSettings(Intent(Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES, Uri.parse("package:${context.packageName}")))
                }
                Action(R.string.update_install, viewModel::installUpdate)
            }
            else -> Action(R.string.update_check, viewModel::checkUpdate)
        }
    }
}

@Composable
private fun Action(label: Int, onClick: () -> Unit) {
    TextButton(onClick = onClick, contentPadding = PaddingValues(0.dp)) { Text(stringResource(label)) }
}
