package top.writerpass.ollamanager.framework

import top.writerpass.kmplibrary.coroutine.withContextDefault
import top.writerpass.kmplibrary.shell.ShellExecutor
import top.writerpass.kmplibrary.shell.ShellResult
import top.writerpass.ollamanager.ollama.Model
import top.writerpass.ollamanager.ollama.OllamaProcess
import top.writerpass.ollamanager.ollama.parseModels
import top.writerpass.ollamanager.ollama.parseOllamaPs

class OllamaHelper {
    private suspend fun String.exec(): ShellResult {
        return ShellExecutor.exec(this)
    }

    private fun String.execBlockly(): ShellResult {
        return ShellExecutor.execBlockly(this@execBlockly)
    }

    fun listBlockly(): List<Model> {
        return "ollama list".execBlockly().stdout.parseModels()
    }

    suspend fun list(): List<Model> {
        return "ollama list".exec().stdout.parseModels()
    }

    suspend fun show(model: String): String {
        return "ollama show $model".exec().stdout
    }

//    suspend fun run(model:String): ShellResult {
//        return "ollama run $model".exec()
//    }

    suspend fun ps(): List<OllamaProcess> {
        return "ollama ps".exec().stdout.parseOllamaPs()
    }

    fun deleteBlockly(model: String) {
        "ollama rm $model".execBlockly()
    }

    suspend fun version(): String {
        return "ollama --version".exec().stdout
    }
}