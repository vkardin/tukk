package io.github.vkardin.tukk.feature.home

import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.snap
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.LifecycleResumeEffect
import io.github.vkardin.tukk.core.ui.R
import io.github.vkardin.tukk.core.ui.TukkColors
import io.github.vkardin.tukk.core.ui.rememberFlash
import kotlin.math.abs
import kotlin.math.max
import kotlin.math.sqrt

private const val SAMPLES = 120
private const val SAMPLE_NS = 45_000_000L

/** Top of the drawing, in m/s² above rest: a little over the least sensitive setting. */
private const val TOP = 27f

/**
 * The main block shows what the program feels: the real movement of the phone,
 * the line a shake has to cross, and a flash when a gesture has fired.
 */
@Composable
internal fun Hearth(
    running: Boolean,
    pulse: Long,
    threshold: Float,
    enabled: Int,
    total: Int,
    onToggle: (Boolean) -> Unit,
) {
    val colors = MaterialTheme.colorScheme
    val flash = running && rememberFlash(pulse)
    val ground by animateColorAsState(
        when {
            flash -> TukkColors.Spark
            running -> TukkColors.Heat
            else -> colors.surfaceContainer
        },
        if (flash) snap() else tween(700), label = "ground",
    )
    val ink = if (running) TukkColors.Burnt else colors.onSurface
    Column(Modifier.fillMaxWidth().background(ground)) {
        Row(
            Modifier.fillMaxWidth().toggleable(running, role = Role.Switch, onValueChange = onToggle)
                .padding(start = 24.dp, end = 24.dp, top = 22.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(Modifier.weight(1f)) {
                Text(
                    stringResource(if (running) R.string.ember_active else R.string.ember_paused),
                    color = ink, style = MaterialTheme.typography.headlineLarge,
                )
                Text(
                    stringResource(R.string.active_count, enabled, total), Modifier.padding(top = 4.dp),
                    color = ink, style = MaterialTheme.typography.bodyLarge,
                )
            }
            Switch(
                running, onCheckedChange = null, modifier = Modifier.padding(start = 12.dp),
                colors = SwitchDefaults.colors(checkedTrackColor = TukkColors.Burnt, checkedThumbColor = TukkColors.Heat),
            )
        }
        MotionTrace(threshold, ink, Modifier.fillMaxWidth().padding(top = 14.dp).height(118.dp))
        Text(
            stringResource(R.string.motion_hint),
            Modifier.fillMaxWidth().background(if (running) TukkColors.Burnt else colors.surfaceContainerHighest)
                .padding(horizontal = 24.dp, vertical = 10.dp),
            color = if (running) TukkColors.Spark else colors.onSurfaceVariant, style = MaterialTheme.typography.bodySmall,
        )
    }
}

/** The last seconds of movement as peaks rising from the bottom, newest on the right. */
@Composable
private fun MotionTrace(threshold: Float, ink: Color, modifier: Modifier) {
    val context = LocalContext.current
    val values = remember { FloatArray(SAMPLES) }
    var tick by remember { mutableIntStateOf(0) }
    LifecycleResumeEffect(Unit) {
        val sensors = context.getSystemService(SensorManager::class.java)
        var slot = 0L
        var peak = 0f
        val listener = object : SensorEventListener {
            override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) = Unit
            override fun onSensorChanged(event: SensorEvent) {
                val (x, y, z) = event.values
                peak = max(peak, abs(sqrt(x * x + y * y + z * z) - SensorManager.GRAVITY_EARTH))
                if (event.timestamp - slot < SAMPLE_NS) return
                slot = event.timestamp
                values.copyInto(values, 0, 1)
                values[SAMPLES - 1] = peak
                peak = 0f
                tick++
            }
        }
        sensors.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)?.let { sensors.registerListener(listener, it, SensorManager.SENSOR_DELAY_GAME) }
        onPauseOrDispose { sensors.unregisterListener(listener) }
    }
    Canvas(modifier) {
        tick // redraws with every new sample
        fun y(v: Float) = size.height * (1f - (0.035f + v / TOP).coerceAtMost(1f))
        val step = size.width / (SAMPLES - 1)
        val path = Path().apply {
            moveTo(0f, size.height)
            lineTo(0f, y(values[0]))
            for (i in 1 until SAMPLES) {
                val from = (i - 1) * step
                val middle = from + step / 2
                cubicTo(middle, y(values[i - 1]), middle, y(values[i]), i * step, y(values[i]))
            }
            lineTo(size.width, size.height)
            close()
        }
        drawPath(path, ink)
        val line = y(threshold - SensorManager.GRAVITY_EARTH)
        drawLine(
            ink, Offset(0f, line), Offset(size.width, line), 2.dp.toPx(),
            pathEffect = PathEffect.dashPathEffect(floatArrayOf(9.dp.toPx(), 7.dp.toPx())),
        )
    }
}
