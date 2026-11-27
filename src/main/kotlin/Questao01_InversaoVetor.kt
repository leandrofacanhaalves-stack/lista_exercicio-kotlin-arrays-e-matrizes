//Questão 1 - Inversão de Vetor
fun main() {
    val numeros = intArrayOf(10, 20, 30, 40, 50, 60)
    var inicio = 0
    var fim = numeros.size - 1
    //Troca os elementos das extremidades, avançando para o centro.
    while (inicio < fim) {
        val temporario = numeros[inicio]
        numeros[inicio] = numeros[fim]
        numeros[fim] = temporario
        inicio++
        fim--
    }
    println("Vetor invertido: ${numeros.contentToString()}")
}
