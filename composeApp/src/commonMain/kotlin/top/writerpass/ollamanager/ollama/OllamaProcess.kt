package top.writerpass.ollamanager.ollama

data class OllamaProcess(
    val name: String,
    val id: String,
    val size: String,
    val processor: String,
    val context: String,
    val until: String
)

fun String.parseOllamaPs(): List<OllamaProcess> {
    val output = this
    val lines = output
        .lineSequence()
        .map { it.trim() }
        .filter { it.isNotEmpty() }
        .toList()

    if (lines.isEmpty()) return emptyList()

    // 跳过表头
    return lines.drop(1).mapNotNull { line ->
        val parts = line.split(Regex("\\s{2,}")) // 按2个以上空格切分
        if (parts.size >= 6) {
            OllamaProcess(
                name = parts[0],
                id = parts[1],
                size = parts[2],
                processor = parts[3],
                context = parts[4],
                until = parts[5]
            )
        } else {
            null
        }
    }
}

