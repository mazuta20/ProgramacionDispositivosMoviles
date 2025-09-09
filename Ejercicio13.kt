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

    for (i in 0 until N) {
        for (j in 0 until N) {
            A[i][j] = if (i == 0 || i == N - 1 || j == 0 || j == N - 1) 1 else 0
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
