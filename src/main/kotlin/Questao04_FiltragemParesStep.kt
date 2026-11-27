//Questão 4 - Filtragem de Pares com Step
fun main() {
    val numeros = IntArray(20) { indice -> indice + 1 }
    var soma = 0
    //Percorre os índices 0, 2, 4, ..., 18.
    for (indice in numeros.indices step 2) {
        println("Índice $indice: valor ${numeros[indice]}")
        soma += numeros[indice]
    }
    println("Soma dos valores em índices pares: $soma")
}
