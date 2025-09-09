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

    var top = 0
    var bottom = N - 1
    var left = 0
    var right = N - 1

    while (top <= bottom && left <= right) {
        // recorrer fila superior de derecha a izquierda
        for (j in right downTo left) {
            A[top][j] = num++
        }
        top++

        // recorrer columna izquierda de arriba a abajo
        for (i in top..bottom) {
            A[i][left] = num++
        }
        left++

        // recorrer fila inferior de izquierda a derecha
        for (j in left..right) {
            A[bottom][j] = num++
        }
        bottom--

        // recorrer columna derecha de abajo a arriba
        for (i in bottom downTo top) {
            A[i][right] = num++
        }
        right--
    }

    println("\nMatriz generada:")
    for (i in 0 until N) {
        for (j in 0 until N) {
            print("${A[i][j]}\t")
        }
        println()
    }
}
