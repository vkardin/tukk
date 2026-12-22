package io.github.vkardin.tukk.core.ui

import android.os.SystemClock
import androidx.annotation.StringRes
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.unit.dp
import io.github.vkardin.tukk.core.model.TriggerKind
import kotlinx.coroutines.delay

/** Settings that belong together; no box around them, the heading above is enough. */
@Composable
fun SettingsCard(content: @Composable ColumnScope.() -> Unit) {
    Column(Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(6.dp), content = content)
}

@Composable
fun SectionTitle(@StringRes title: Int) {
    Text(stringResource(title), Modifier.padding(top = 10.dp), style = MaterialTheme.typography.titleLarge)
}

/** A whole-row switch; TalkBack reads the label and the state together. */
@Composable
fun ToggleRow(@StringRes label: Int, checked: Boolean, enabled: Boolean = true, onChange: (Boolean) -> Unit) {
    Row(
        Modifier.fillMaxWidth().heightIn(min = 52.dp)
            .toggleable(checked, enabled = enabled, role = Role.Switch, onValueChange = onChange),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(stringResource(label), Modifier.weight(1f))
        Switch(checked, onCheckedChange = null, enabled = enabled, modifier = Modifier.padding(start = 12.dp))
    }
}

@Composable
fun ChoiceRow(@StringRes label: Int, selected: Boolean, onClick: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().heightIn(min = 48.dp)
            .selectable(selected, role = Role.RadioButton, onClick = onClick),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        RadioButton(selected, onClick = null)
        Spacer(Modifier.width(14.dp))
        Text(stringResource(label))
    }
}

/** What the hand does with the phone, drawn: the phone in the text colour, the movement in heat. */
@Composable
fun GestureIcon(kind: TriggerKind, modifier: Modifier = Modifier.size(52.dp)) {
    val ink = MaterialTheme.colorScheme.onSurface
    val heat = MaterialTheme.colorScheme.primary
    Canvas(modifier.clearAndSetSemantics {}) {
        val u = size.minDimension / 48f
        val line = Stroke(3f * u, cap = StrokeCap.Round, join = StrokeJoin.Round)
        fun phone(x: Float, y: Float, w: Float = 16f, h: Float = 28f) =
            drawRoundRect(ink, Offset(x * u, y * u), Size(w * u, h * u), CornerRadius(3.5f * u), style = line)
        fun arc(cx: Float, cy: Float, r: Float, from: Float, sweep: Float) =
            drawArc(heat, from, sweep, false, Offset((cx - r) * u, (cy - r) * u), Size(2 * r * u, 2 * r * u), style = line)
        when (kind) {
            TriggerKind.SHAKE -> {
                phone(16f, 10f)
                arc(24f, 24f, 15f, 150f, 60f); arc(24f, 24f, 15f, -30f, 60f)
                arc(24f, 24f, 21f, 157f, 46f); arc(24f, 24f, 21f, -23f, 46f)
            }
            TriggerKind.CHOP -> {
                rotate(-32f, Offset(19f * u, 28f * u)) { phone(12f, 14f, 14f, 27f) }
                arc(14f, 42f, 26f, -62f, 42f); arc(14f, 42f, 33f, -58f, 36f)
            }
            TriggerKind.BACK_TAP -> {
                phone(6f, 10f)
                drawCircle(heat, 3.4f * u, Offset(32f * u, 24f * u))
                arc(32f, 24f, 8.5f, -55f, 110f); arc(32f, 24f, 14f, -50f, 100f)
            }
            TriggerKind.FACE_DOWN -> {
                drawLine(ink, Offset(6f * u, 41f * u), Offset(42f * u, 41f * u), 3f * u, StrokeCap.Round)
                drawRoundRect(ink, Offset(10f * u, 31f * u), Size(28f * u, 6f * u), CornerRadius(2.5f * u))
                arc(24f, 24f, 14f, -170f, 150f)
                val tip = Path().apply { moveTo(31f * u, 17.5f * u); lineTo(37.5f * u, 19.5f * u); lineTo(39.5f * u, 12.5f * u) }
                drawPath(tip, heat, style = line)
            }
            TriggerKind.VOLUME -> {
                phone(9f, 8f, 18f, 32f)
                drawLine(heat, Offset(33f * u, 14f * u), Offset(33f * u, 21f * u), 4.5f * u, StrokeCap.Round)
                drawLine(heat, Offset(33f * u, 28f * u), Offset(33f * u, 35f * u), 4.5f * u, StrokeCap.Round)
                drawLine(heat, Offset(40f * u, 17.5f * u), Offset(45f * u, 17.5f * u), 2.5f * u, StrokeCap.Round)
                drawLine(heat, Offset(42.5f * u, 15f * u), Offset(42.5f * u, 20f * u), 2.5f * u, StrokeCap.Round)
                drawLine(heat, Offset(40f * u, 31.5f * u), Offset(45f * u, 31.5f * u), 2.5f * u, StrokeCap.Round)
            }
        }
    }
}

/** True for a moment after a gesture has fired. */
@Composable
fun rememberFlash(pulse: Long): Boolean {
    var flashing by remember { mutableStateOf(false) }
    LaunchedEffect(pulse) {
        val remaining = FLASH_MS - (SystemClock.elapsedRealtime() - pulse)
        flashing = pulse > 0 && remaining > 0
        if (flashing) delay(remaining)
        flashing = false
    }
    return flashing
}

/**
 * The ember mark in its three states: smoldering while paused, glowing while
 * gestures are active and a short flash after a gesture fires.
 */
@Composable
fun Ember(pulse: Long, active: Boolean, modifier: Modifier = Modifier) {
    val flashing = rememberFlash(pulse)
    val drawable = when {
        flashing -> R.drawable.ic_ember_flash
        active -> R.drawable.ic_ember
        else -> R.drawable.ic_ember_dim
    }
    val description = stringResource(if (active) R.string.ember_active else R.string.ember_paused)
    Image(painterResource(drawable), description, modifier)
}

private const val FLASH_MS = 600L
