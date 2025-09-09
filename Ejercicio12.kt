fun main() {
    print("Ingrese un valor impar mayor que 3: ")
    val N = readLine()?.toIntOrNull() ?: run {
        println("Entrada inválida"); return
    }
    if (N % 2 == 0 || N <= 3) {
        println("Error: N debe ser impar y mayor que 3")
        return
    }

    val A = Array(N) { IntArray(N) }
    val mid = N / 2

    for (i in 0 until N) {
        for (j in 0 until N) {
            // Pone 4 si se cumple cualquiera de estas condiciones; si no, pone 1.
            A[i][j] = if (
                j == 0 || j == N - 1 ||        // columna izquierda o derecha
                i == mid ||                    // fila central
                i == j ||                      // diagonal principal
                i + j == N - 1                 // diagonal secundaria
            ) 4 else 1
        }
    }

    println("\nMatriz generada:")
    for (i in 0 until N) {
        for (j in 0 until N) {
            print("${A[i][j]} ")
        }
        println()
    }
}
