package top.writerpass.ollamanager.framework

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.outlined.Home
import androidx.compose.runtime.rememberCoroutineScope
import top.writerpass.cmpframework.LocalNavControllerWrapper
import top.writerpass.cmpframework.page.IMainPages
import top.writerpass.cmpframework.page.MainPage
import top.writerpass.cmplibrary.LaunchedEffectOdd
import top.writerpass.cmplibrary.compose.FullSizeRow
import top.writerpass.cmplibrary.compose.OutlinedButton
import top.writerpass.cmplibrary.compose.OutlinedTextFiled
import top.writerpass.cmplibrary.compose.Text
import top.writerpass.cmplibrary.utils.Mutable
import top.writerpass.kmplibrary.coroutine.launchDefault
import top.writerpass.kmplibrary.utils.println
import top.writerpass.ollamanager.utils.ProcessUtils

//object OllamaHelper{
//    fun
//}

internal object MainPages : IMainPages {

    val homePage = MainPage(
        route = "home",
        label = "Home",
        icon = Icons.Outlined.Home,
        selectedIcon = Icons.Filled.Home,
        content = { it ->
            FullSizeRow {
                val scope = rememberCoroutineScope()
                val processName = Mutable.SomeString("Foxmail.exe")
                processName.OutlinedTextFiled(label = "Process name")
                "Check If Running".OutlinedButton {
                    scope.launchDefault {
                        ProcessUtils.isProcessRunning(processName.value).let { isRunning ->
                            "${processName.value} is ${if (isRunning) "running" else "not running"}".println()
                        }
                    }
                }
                val navController = LocalNavControllerWrapper.current
//                LaunchedEffectOdd {
//                    ProcessUtils.isProcessRunning("explorer.exe").let { isRunning ->
//                        "explorer is ${if (isRunning) "running" else "not running"}".println()
//                    }
//                    ProcessUtils.getRunningProcesses().forEach { println("processName:$it") }
//                }
            }
        }
    )

    override val pages: List<MainPage> = listOf(
        homePage,
    )

}