package top.writerpass.ollamanager

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import org.jetbrains.compose.ui.tooling.preview.Preview
import top.writerpass.cmpframework.Framework
import top.writerpass.cmpframework.LocalNavControllerWrapper
import top.writerpass.cmpframework.navigation.wrapper
import top.writerpass.ollamanager.framework.MainPages
import top.writerpass.ollamanager.framework.OllamaViewModel
import top.writerpass.ollamanager.theme.AppTheme

val LocalOllamaViewModel = staticCompositionLocalOf<OllamaViewModel> {
    error("No OllamaViewModel provided")
}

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
        val ollamaViewModel = viewModel { OllamaViewModel() }

        CompositionLocalProvider(
            LocalNavControllerWrapper provides navControllerWrapper,
            LocalOllamaViewModel provides ollamaViewModel
        ) {
            Framework(
                startPage = MainPages.homePage,
                pages = null,
                mainPages = MainPages
            )
        }
    }
}
