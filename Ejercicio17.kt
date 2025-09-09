fun main() {
    print("Ingrese N (impar y > 3): ")
    val N = readLine()?.toIntOrNull() ?: run {
        println("Entrada inválida"); return
    }
    if (N % 2 == 0 || N <= 3) {
        println("Error: N debe ser impar y mayor que 3"); return
    }

    val A = Array(N) { IntArray(N) { 0 } }

    // Regla: primera fila, última fila, o diagonal secundaria (i + j == N - 1) => 1
    for (i in 0 until N) {
        for (j in 0 until N) {
            if (i == 0 || i == N - 1 || i + j == N - 1) {
                A[i][j] = 1
            }
        }
    }

    // Imprimir matriz
    for (i in 0 until N) {
        println(A[i].joinToString(" "))
    }
}
