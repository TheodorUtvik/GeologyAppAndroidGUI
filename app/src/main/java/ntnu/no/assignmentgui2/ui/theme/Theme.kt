package ntnu.no.assignmentgui2.ui.theme

import androidx.compose.material3.MaterialTheme

import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

@Composable
fun GeologyAppTheme(content: @Composable () -> Unit) { //content lambda, UI can pass elements into it
    MaterialTheme( //Theme for colors, shapes, fonts, etc.
        colorScheme = lightColorScheme(), //using this color palette
        typography = Typography, //text styles
        content = content //Apply theme on content UI
    )
}
