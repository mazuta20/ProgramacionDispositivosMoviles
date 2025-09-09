fun main() {
    print("Ingrese N (impar y > 3): ")
    val N = readLine()?.trim()?.toIntOrNull() ?: run {
        println("Entrada inválida"); return
    }
    if (N % 2 == 0 || N <= 3) {
        println("Error: N debe ser impar y mayor que 3"); return
    }

    val A = Array(N) { IntArray(N) { 0 } }

    var valor = 1
    var filaInicio = 0
    var filaFin = N - 1
    var colInicio = 0
    var colFin = N - 1

    while (filaInicio <= filaFin && colInicio <= colFin) {
        // → derecha
        for (j in colInicio..colFin) {
            A[filaInicio][j] = valor++
        }
        filaInicio++

        // ↓ abajo
        for (i in filaInicio..filaFin) {
            A[i][colFin] = valor++
        }
        colFin--

        // ← izquierda
        if (filaInicio <= filaFin) {
            for (j in colFin downTo colInicio) {
                A[filaFin][j] = valor++
            }
            filaFin--
        }

        // ↑ arriba
        if (colInicio <= colFin) {
            for (i in filaFin downTo filaInicio) {
                A[i][colInicio] = valor++
            }
            colInicio++
        }
    }

    // imprimir matriz
    for (i in 0 until N) {
        println(A[i].joinToString(" ") { it.toString().padStart(2, ' ') })
    }
}
