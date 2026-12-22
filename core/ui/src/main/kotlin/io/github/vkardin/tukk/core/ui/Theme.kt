package io.github.vkardin.tukk.core.ui

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import io.github.vkardin.tukk.core.model.AppSettings
import io.github.vkardin.tukk.core.model.ThemeMode

/** Two colours: burnt ground and heat. Spark is the flash of a gesture. */
object TukkColors {
    val Heat = Color(0xFFFF7A35)
    val Spark = Color(0xFFFFE0B0)
    val Burnt = Color(0xFF2A1106)
}

private val DarkColors = darkColorScheme(
    primary = Color(0xFFFF8F52), onPrimary = TukkColors.Burnt,
    background = Color(0xFF1F0F07), surface = Color(0xFF1F0F07),
    surfaceContainerLow = Color(0xFF2B160B), surfaceContainer = Color(0xFF321A0E),
    surfaceContainerHigh = Color(0xFF3B2012), surfaceContainerHighest = Color(0xFF4A2A19),
    onSurface = Color(0xFFFFEDE2), onBackground = Color(0xFFFFEDE2), onSurfaceVariant = Color(0xFFD9B5A1),
    secondaryContainer = Color(0xFF5A2E17), onSecondaryContainer = TukkColors.Spark,
    outline = Color(0xFF9A6B52), outlineVariant = Color(0xFF4A2A19), error = Color(0xFFFFB3A3),
)

private val LightColors = lightColorScheme(
    primary = Color(0xFFA83B05), onPrimary = Color.White,
    background = Color(0xFFFFE6D8), surface = Color(0xFFFFE6D8),
    surfaceContainerLow = Color(0xFFFFF6F1), surfaceContainer = Color(0xFFFFD9C4),
    surfaceContainerHigh = Color(0xFFFFF6F1), surfaceContainerHighest = Color(0xFFF7C6AB),
    onSurface = TukkColors.Burnt, onBackground = TukkColors.Burnt, onSurfaceVariant = Color(0xFF75452D),
    secondaryContainer = Color(0xFFFFC7A8), onSecondaryContainer = TukkColors.Burnt,
    outline = Color(0xFFA5745B), outlineVariant = Color(0xFFEDBFA6),
)

private val Display = FontFamily(Font(R.font.geologica_bold, FontWeight.Bold), Font(R.font.geologica_semibold, FontWeight.SemiBold))
private val Body = FontFamily(Font(R.font.onest_regular, FontWeight.Normal), Font(R.font.onest_semibold, FontWeight.SemiBold))

private val TukkTypography = Typography().let { base ->
    fun TextStyle.display(size: Int, weight: FontWeight = FontWeight.Bold) =
        copy(fontFamily = Display, fontWeight = weight, fontSize = size.sp, lineHeight = (size * 1.15f).sp, letterSpacing = (-0.025).em)
    Typography(
        displaySmall = base.displaySmall.display(38),
        headlineLarge = base.headlineLarge.display(32),
        headlineMedium = base.headlineMedium.display(28),
        headlineSmall = base.headlineSmall.display(23),
        titleLarge = base.titleLarge.display(23),
        titleMedium = base.titleMedium.display(19, FontWeight.SemiBold),
        bodyLarge = base.bodyLarge.copy(fontFamily = Body, letterSpacing = 0.sp),
        bodyMedium = base.bodyMedium.copy(fontFamily = Body, fontSize = 15.sp, letterSpacing = 0.sp),
        bodySmall = base.bodySmall.copy(fontFamily = Body, fontSize = 14.sp, lineHeight = 20.sp, letterSpacing = 0.sp),
        labelLarge = base.labelLarge.copy(fontFamily = Body, fontWeight = FontWeight.SemiBold, fontSize = 16.sp, letterSpacing = 0.sp),
        labelMedium = base.labelMedium.copy(fontFamily = Body, fontWeight = FontWeight.SemiBold, letterSpacing = 0.sp),
    )
}

private val TukkShapes = Shapes(
    extraSmall = RoundedCornerShape(6.dp), small = RoundedCornerShape(8.dp), medium = RoundedCornerShape(8.dp),
    large = RoundedCornerShape(10.dp), extraLarge = RoundedCornerShape(12.dp),
)

@Composable
fun AppSettings.isDark(): Boolean = when (theme) {
    ThemeMode.DARK -> true
    ThemeMode.LIGHT -> false
    ThemeMode.SYSTEM -> isSystemInDarkTheme()
}

@Composable
fun TukkTheme(settings: AppSettings, content: @Composable () -> Unit) {
    val context = LocalContext.current
    val dark = settings.isDark()
    val colors = when {
        settings.dynamicColor && Build.VERSION.SDK_INT >= 31 ->
            if (dark) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        dark -> DarkColors
        else -> LightColors
    }
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = context.findActivity()?.window ?: return@SideEffect
            // The app theme can differ from the system theme, so system bar icons follow the app.
            window.setBackgroundDrawable(android.graphics.drawable.ColorDrawable(colors.background.toArgb()))
            WindowCompat.getInsetsController(window, view).apply {
                isAppearanceLightStatusBars = !dark
                isAppearanceLightNavigationBars = !dark
            }
        }
    }
    MaterialTheme(colorScheme = colors, typography = TukkTypography, shapes = TukkShapes, content = content)
}

private tailrec fun Context.findActivity(): Activity? = when (this) {
    is Activity -> this
    is ContextWrapper -> baseContext.findActivity()
    else -> null
}
