package top.writerpass.ollamanager.utils

import java.io.BufferedReader
import java.io.InputStreamReader

object ProcessUtils {
    
    /**
     * 检查指定进程是否在运行
     * @param processName 进程名称或部分名称
     * @return 如果进程在运行返回true，否则返回false
     */
    suspend fun isProcessRunning(processName: String): Boolean {
        return try {
            val processList = getRunningProcesses()
            processList.any { it.contains(processName, ignoreCase = true) }
        } catch (e: Exception) {
            false
        }
    }
    
    /**
     * 获取所有正在运行的进程列表
     * @return 进程名称列表
     */
    fun getRunningProcesses(): List<String> {
        return try {
            val os = System.getProperty("os.name").lowercase()
            val command = when {
                os.contains("win") -> "tasklist"
                os.contains("mac") -> "ps -ax"
                else -> "ps -e" // Linux and other Unix-like systems
            }
            
            val process = Runtime.getRuntime().exec(command)
            val reader = BufferedReader(InputStreamReader(process.inputStream))
            val processes = mutableListOf<String>()
            
            reader.lines().forEach { line ->
                when {
                    os.contains("win") -> {
                        // Windows tasklist format: 映像名称                       PID 会话名              会话#       内存使用
                        if (line.trim().isNotEmpty() && !line.startsWith("映像名称")) {
                            val parts = line.trim().split(Regex("\\s+"))
                            if (parts.isNotEmpty()) {
                                processes.add(parts[0])
                            }
                        }
                    }
                    else -> {
                        // Unix-like ps format: PID TTY          TIME CMD
                        if (line.trim().isNotEmpty() && !line.startsWith("PID")) {
                            val parts = line.trim().split(Regex("\\s+"))
                            if (parts.size >= 4) {
                                processes.add(parts.last())
                            }
                        }
                    }
                }
            }
            
            reader.close()
            processes.distinct()
        } catch (e: Exception) {
            emptyList()
        }
    }
    
    /**
     * 通过PID检查进程是否在运行
     * @param pid 进程ID
     * @return 如果进程在运行返回true，否则返回false
     */
    fun isProcessRunningByPid(pid: Int): Boolean {
        return try {
            val os = System.getProperty("os.name").lowercase()
            val command = when {
                os.contains("win") -> "tasklist /FI \"PID eq $pid\""
                else -> "ps -p $pid"
            }
            
            val process = Runtime.getRuntime().exec(command)
            val reader = BufferedReader(InputStreamReader(process.inputStream))
            val output = reader.readText()
            reader.close()
            
            when {
                os.contains("win") -> output.contains(pid.toString())
                else -> output.contains(pid.toString())
            }
        } catch (e: Exception) {
            false
        }
    }
    
    /**
     * 获取指定进程的PID列表
     * @param processName 进程名称
     * @return PID列表
     */
    fun getProcessPids(processName: String): List<Int> {
        return try {
            val os = System.getProperty("os.name").lowercase()
            val command = when {
                os.contains("win") -> "wmic process where name='$processName' get ProcessId"
                os.contains("mac") -> "pgrep -f $processName"
                else -> "pgrep -f $processName" // Linux and other Unix-like systems
            }
            
            val process = Runtime.getRuntime().exec(command)
            val reader = BufferedReader(InputStreamReader(process.inputStream))
            val pids = mutableListOf<Int>()
            
            reader.lines().forEach { line ->
                line.trim().takeIf { it.isNotEmpty() && it.matches(Regex("\\d+")) }?.toIntOrNull()?.let { pid ->
                    pids.add(pid)
                }
            }
            
            reader.close()
            pids
        } catch (e: Exception) {
            emptyList()
        }
    }
}