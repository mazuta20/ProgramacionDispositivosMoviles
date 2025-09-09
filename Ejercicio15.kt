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
    var num = 1

    // s = i + j, recorre todas las diagonales de s = 0 .. 2N-2
    for (s in 0 until 2 * N - 1) {
        val iStart = maxOf(0, s - (N - 1))
        val iEnd = minOf(N - 1, s)

        if (s % 2 == 0) {
            // s par: ir de iEnd downTo iStart (de abajo hacia arriba)
            for (i in iEnd downTo iStart) {
                val j = s - i
                A[i][j] = num++
            }
        } else {
            // s impar: ir de iStart..iEnd (de arriba hacia abajo)
            for (i in iStart..iEnd) {
                val j = s - i
                A[i][j] = num++
            }
        }
    }

    println("\nMatriz generada:")
    for (i in 0 until N) {
        for (j in 0 until N) {
            print("${A[i][j]}\t")
        }
        println()
    }
}
