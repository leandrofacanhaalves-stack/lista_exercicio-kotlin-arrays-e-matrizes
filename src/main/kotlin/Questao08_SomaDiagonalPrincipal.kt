//Questão 8 - Análise de Diagonais
fun main() {
    val matriz = arrayOf(
        intArrayOf(1, 2, 3, 4),
        intArrayOf(5, 6, 7, 8),
        intArrayOf(9, 10, 11, 12),
        intArrayOf(13, 14, 15, 16)
    )
    var somaDiagonal = 0
    println("Matriz 4x4:")
    for (linha in matriz.indices) {
        for (coluna in matriz[linha].indices) {
            print("${matriz[linha][coluna]}\t")
            //Na diagonal principal, o índice da linha é igual ao da coluna.
            if (linha == coluna) {
                somaDiagonal += matriz[linha][coluna]
            }
        }
        println()
    }
    println("Soma da diagonal principal: $somaDiagonal")
}
