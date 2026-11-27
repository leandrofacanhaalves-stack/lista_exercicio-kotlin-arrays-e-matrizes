//Questão 7 - Matriz Transposta
fun main() {
    val original = arrayOf(
        intArrayOf(1, 2, 3),
        intArrayOf(4, 5, 6)
    )
    //A matriz original tem 2 linhas e 3 colunas.
    //A transposta terá 3 linhas e 2 colunas.
    val transposta = Array(3) { IntArray(2) }
    for (linha in original.indices) {
        for (coluna in original[linha].indices) {
            transposta[coluna][linha] = original[linha][coluna]
        }
    }
    println("Matriz original (2x3):")
    for (linha in original) {
        println(linha.contentToString())
    }
    println("Matriz transposta (3x2):")
    for (linha in transposta) {
        println(linha.contentToString())
    }
}
