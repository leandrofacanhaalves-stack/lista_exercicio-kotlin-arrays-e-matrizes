//Questão 2 - Busca e Interrupção
fun main() {
    val codigos = arrayOf("TRX100", "TRX205", "TRX310", "TRX415", "TRX520")
    val codigoProcurado = "TRX310"
    var encontrado = false
    for (indice in codigos.indices) {
        if (codigos[indice] == codigoProcurado) {
            println("Código $codigoProcurado encontrado na posição $indice.")
            encontrado = true
            break
        }
    }
    if (!encontrado) {
        println("Código $codigoProcurado não encontrado.")
    }
}
