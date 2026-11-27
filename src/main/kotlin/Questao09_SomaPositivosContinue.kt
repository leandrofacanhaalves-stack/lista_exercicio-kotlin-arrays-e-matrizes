//Questão 9 - Identificação de Zeros com Continue
fun main() {
    val matriz = arrayOf(
        intArrayOf(5, 0, 3),
        intArrayOf(0, 8, -2),
        intArrayOf(4, 0, 7)
    )
    var somaPositivos = 0
    for (linha in matriz.indices) {
        for (coluna in matriz[linha].indices) {
            val valor = matriz[linha][coluna]
            if (valor == 0) {
                continue
            }
            if (valor > 0) {
                somaPositivos += valor
            }
        }
    }
    println("Soma dos valores positivos: $somaPositivos")
}
