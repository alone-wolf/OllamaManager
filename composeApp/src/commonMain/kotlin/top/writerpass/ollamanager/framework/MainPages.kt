package top.writerpass.ollamanager.framework

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CleaningServices
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocalLaundryService
import androidx.compose.material.icons.filled.MiscellaneousServices
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.outlined.Home
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import top.writerpass.cmpframework.page.IMainPages
import top.writerpass.cmpframework.page.MainPage
import top.writerpass.cmplibrary.LaunchedEffectOdd
import top.writerpass.cmplibrary.compose.FullSizeColumn
import top.writerpass.cmplibrary.compose.FullWidthBox
import top.writerpass.cmplibrary.compose.FullWidthColumn
import top.writerpass.cmplibrary.compose.IconButton
import top.writerpass.cmplibrary.compose.OutlinedButton
import top.writerpass.cmplibrary.compose.OutlinedButtonWithConfirm
import top.writerpass.cmplibrary.compose.Text
import top.writerpass.cmplibrary.modifier.onPointerHover
import top.writerpass.cmplibrary.utils.Mutable
import top.writerpass.ollamanager.LocalOllamaViewModel

internal object MainPages : IMainPages {

    val homePage = MainPage(
        route = "home",
        label = "Home",
        icon = Icons.Outlined.Home,
        selectedIcon = Icons.Filled.Home,
        actions = {
            val ollamaViewModel = LocalOllamaViewModel.current
            Icons.Default.Refresh.IconButton {
                ollamaViewModel.list()
            }
            Icons.Default.MiscellaneousServices.IconButton {

            }
        },
        content = { it ->
            FullSizeColumn {
                val ollamaViewModel = LocalOllamaViewModel.current
//                FullWidthRow {
//                    val scope = rememberCoroutineScope()
//                    val processName = Mutable.SomeString("Foxmail.exe")
//                    processName.OutlinedTextFiled(label = "Process name")
//                    "Check If Running".OutlinedButton {
//                        scope.launchDefault {
//                            ProcessUtils.isProcessRunning(processName.value).let { isRunning ->
//                                "${processName.value} is ${if (isRunning) "running" else "not running"}".println()
//                            }
//                        }
//                    }
//
//
//                    val navController = LocalNavControllerWrapper.current
////                LaunchedEffectOdd {
////                    ProcessUtils.isProcessRunning("explorer.exe").let { isRunning ->
////                        "explorer is ${if (isRunning) "running" else "not running"}".println()
////                    }
////                    ProcessUtils.getRunningProcesses().forEach { println("processName:$it") }
////                }
//                }
                FullWidthColumn {
                    LazyColumn {
                        items(
                            items = ollamaViewModel.models,
                            key = { it -> it.id },
                            itemContent = {
                                val showDetail = Mutable.SomeBoolean(false)
                                val showActions = Mutable.SomeBoolean(false)
                                FullWidthBox(
                                    modifier = Modifier
                                        .height(60.dp)
                                        .clickable { showDetail.value = true }
                                        .padding(horizontal = 16.dp)
                                        .onPointerHover(
                                            onHover = { showActions.value = true },
                                            onNotHover = { showActions.value = false }
                                        ),
                                ) {
                                    it.name.Text(modifier = Modifier.align(Alignment.CenterStart))
                                    Row(modifier = Modifier.align(Alignment.CenterEnd)) {
                                        AnimatedVisibility(
                                            visible = showActions.value,
                                            enter = fadeIn() + slideInHorizontally(initialOffsetX = { it / 2 }),
                                            exit = fadeOut() + slideOutHorizontally(targetOffsetX = { it / 2 })
                                        ) {
                                            Row(
                                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                                modifier = Modifier.background(MaterialTheme.colorScheme.surface),
                                            ) {
                                                "Run".OutlinedButton { }
                                                "Detail".OutlinedButton { showDetail.value = true }
                                                "Delete".OutlinedButtonWithConfirm { ollamaViewModel.delete(it.name) }
                                            }
                                        }
                                    }
                                }
                                if (showDetail.value) {
                                    Dialog(
                                        onDismissRequest = { showDetail.value = false },
                                        properties = remember { DialogProperties() },
                                        content = {
                                            val detail = Mutable.SomeString("Loading...")
                                            LaunchedEffectOdd {
                                                ollamaViewModel.show(it.name) {
                                                    detail.value = it
                                                }
                                            }
                                            Column(
                                                modifier = Modifier.fillMaxWidth()
                                                    .fillMaxHeight(0.8f)
                                                    .clip(RoundedCornerShape(16.dp))
                                                    .background(Color.Blue)
                                                    .padding(horizontal = 16.dp)
                                                    .verticalScroll(rememberScrollState())
                                            ) {
                                                Spacer(modifier = Modifier.height(16.dp))
                                                it.name.Text()
                                                Spacer(modifier = Modifier.height(16.dp))
                                                detail.value.Text()
                                                Spacer(modifier = Modifier.height(16.dp))
                                            }
                                        }
                                    )
                                }
                            }
                        )
                    }
                }
            }
        }
    )

    override val pages: List<MainPage> = listOf(
        homePage,
    )

}