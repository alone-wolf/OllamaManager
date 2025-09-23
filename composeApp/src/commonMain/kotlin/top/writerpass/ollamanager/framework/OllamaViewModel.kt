package top.writerpass.ollamanager.framework

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CoroutineScope
import top.writerpass.kmplibrary.coroutine.launchDefault
import top.writerpass.kmplibrary.utils.println
import top.writerpass.ollamanager.ollama.Model

class OllamaViewModel : ViewModel() {
    val models = mutableStateListOf<Model>()
    private val ollamaHelper = OllamaHelper()
    private fun runInScope(block: suspend CoroutineScope.() -> Unit) {
        viewModelScope.launchDefault(block)
    }

    fun list() = runInScope {
        ollamaHelper.list().let { it ->
            models.clear()
            models += it
            it.forEach { it.println() }
        }
    }

    init {
        list()
    }

    fun show(model: String) = runInScope {
        ollamaHelper.show(model).println()
    }

    fun show(model: String, result: suspend (String) -> Unit) = runInScope {
        result(ollamaHelper.show(model = model))
    }

    fun ps() = runInScope {
        ollamaHelper.ps().forEach { it.println() }
    }

    fun delete(model: String) = runInScope {
        ollamaHelper.deleteBlockly(model)
        ollamaHelper.listBlockly().let { it ->
            models.clear()
            models += it
            it.forEach { it.println() }
        }
    }

    fun version() = runInScope {
        ollamaHelper.version().println()
    }
}