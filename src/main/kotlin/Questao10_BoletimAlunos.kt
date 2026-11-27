//Questão 10 - Boletim de Alunos
fun main() {
    //Cada linha representa um aluno, cada coluna representa uma nota.
    val notas = Array(3) { DoubleArray(2) }
    notas[0][0] = 8.0
    notas[0][1] = 7.0

    notas[1][0] = 6.0
    notas[1][1] = 5.5

    notas[2][0] = 9.0
    notas[2][1] = 8.5

    var somaMedias = 0.0
    for (aluno in notas.indices) {
        val media = (notas[aluno][0] + notas[aluno][1]) / 2
        somaMedias += media
        if (media >= 7.0) {
            println("Aluno ${aluno + 1}: média ${"%.2f".format(media)} - Aprovado")
        } else {
            println("Aluno ${aluno + 1}: média ${"%.2f".format(media)} - Reprovado")
        }
    }
    val mediaGeral = somaMedias / notas.size
    println("Média geral da turma: ${"%.2f".format(mediaGeral)}")
}
