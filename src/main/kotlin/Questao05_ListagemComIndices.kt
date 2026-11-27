//Questão 5 - Listagem com Índices
fun main() {
    val tarefas = arrayOf(
        "Estudar Kotlin",
        "Fazer os exercícios",
        "Revisar arrays",
        "Praticar matrizes",
        "Enviar atividade"
    )
    for ((indice, tarefa) in tarefas.withIndex()) {
        println("Tarefa ${indice + 1}: $tarefa")
    }
}
