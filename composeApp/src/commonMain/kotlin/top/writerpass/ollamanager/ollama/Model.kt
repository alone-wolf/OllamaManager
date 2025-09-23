package top.writerpass.ollamanager.ollama

data class Model(
    val name: String,
    val id: String,
    val size: String,
    val modified: String
)

fun String.parseModels(): List<Model> {
    val output = this
    val lines = output
        .lineSequence()
        .map { it.trim() }
        .filter { it.isNotEmpty() }
        .toList()

    if (lines.isEmpty()) return emptyList()

    // 跳过第一行表头
    return lines.drop(1).mapNotNull { line ->
        // 根据连续空格切分
        val parts = line.split(Regex("\\s{2,}")) // 2个以上空格作为分隔符
        if (parts.size >= 4) {
            Model(
                name = parts[0],
                id = parts[1],
                size = parts[2],
                modified = parts[3]
            )
        } else {
            null
        }
    }
}
