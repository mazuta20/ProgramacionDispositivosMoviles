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

    // Recorremos diagonales i - j = k (solo la parte inferior incluyendo diagonal principal)
    for (k in 0 until N) {
        val len = N - k                      // cantidad de celdas en esta diagonal dentro del triángulo inferior
        for (idx in 0 until len) {
            val i = k + idx                  // avanza hacia abajo
            val j = idx                      // avanza hacia la derecha

            // k par: escribir bloque en orden inverso; k impar: en orden directo
            A[i][j] = if (k % 2 == 0) valor + (len - 1 - idx) else valor + idx
        }
        valor += len                          // siguiente bloque de números para la próxima diagonal
    }

    // Imprimir matriz
    for (i in 0 until N) {
        println(A[i].joinToString(" "))
    }
}
