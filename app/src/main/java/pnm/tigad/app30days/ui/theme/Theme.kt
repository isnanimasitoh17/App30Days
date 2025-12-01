package pnm.tigad.app30days.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val PinkSoft = Color(0xFFFFD9E6)
val BoneWhite = Color(0xFFF8F5F2)
val DarkText = Color(0xFF3A3A3A)

private val LightColors = lightColorScheme(
    primary = PinkSoft,
    secondary = PinkSoft,
    background = PinkSoft,
    surface = BoneWhite,
    onPrimary = DarkText,
    onSecondary = DarkText,
    onBackground = DarkText,
    onSurface = DarkText
)

@Composable
fun App30DaysTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColors,
        typography = Typography,
        shapes = Shapes,
        content = content
    )
}