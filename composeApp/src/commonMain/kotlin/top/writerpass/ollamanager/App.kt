package top.writerpass.ollamanager

import androidx.compose.animation.animateColor
import androidx.compose.animation.core.animateDp
import androidx.compose.animation.core.updateTransition
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.rememberNavController
import org.jetbrains.compose.ui.tooling.preview.Preview
import top.writerpass.cmpframework.Framework
import top.writerpass.cmpframework.LocalNavControllerWrapper
import top.writerpass.cmpframework.navigation.wrapper
import top.writerpass.cmplibrary.compose.FullSizeBox
import top.writerpass.cmplibrary.modifier.onPointerHover
import top.writerpass.ollamanager.framework.MainPages
import top.writerpass.ollamanager.theme.AppTheme

@Preview
@Composable
internal fun App() = AppTheme {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background,
        contentColor = MaterialTheme.colorScheme.onBackground
    ) {
        val navController = rememberNavController()
        val navControllerWrapper = remember { navController.wrapper }
        CompositionLocalProvider(
            LocalNavControllerWrapper provides navControllerWrapper
        ) {
            Framework(
                startPage = MainPages.homePage,
                pages = null,
                mainPages = MainPages
            )
        }
    }
}
