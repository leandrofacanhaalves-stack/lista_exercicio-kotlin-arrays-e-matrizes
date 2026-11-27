//Questão 3 - Média de Temperaturas
fun main() {
    val temperaturas = doubleArrayOf(28.5, 30.0, 27.0, 32.5, 29.0, 31.0, 26.5)
    var soma = 0.0
    for (temperatura in temperaturas) {
        soma += temperatura
    }
    val media = soma / temperaturas.size
    println("Média da semana: ${"%.2f".format(media)} °C")
    println("Dias com temperatura acima da média:")
    for (indice in temperaturas.indices) {
        if (temperaturas[indice] > media) {
            //O índice começa em zero, por isso somamos 1 para mostrar o dia.
            println("Dia ${indice + 1}: ${temperaturas[indice]} °C")
        }
    }
}