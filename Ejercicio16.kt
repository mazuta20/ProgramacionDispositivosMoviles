fun main() {
    print("Ingrese un valor impar mayor que 3: ")
    val N = readLine()?.toIntOrNull() ?: run {
        println("Entrada inválida"); return
    }
    if (N % 2 == 0 || N <= 3) {
        println("Error: N debe ser impar y mayor que 3")
        return
    }

    val A = Array(N) { IntArray(N) { 0 } }
    var num = 1

    // d = offset respecto a la diagonal principal (j = i + d)
    for (d in 0 until N) {
        for (i in 0 until N - d) {
            val j = i + d
            A[i][j] = num++
        }
    }

    // Imprimir con ancho fijo para que se vea alineado
    val width = (N * N).toString().length + 1
    val fmt = "%${width}d"
    println("\nMatriz generada:")
    for (i in 0 until N) {
        for (j in 0 until N) {
            print(String.format(fmt, A[i][j]))
        }
        println()
    }
}
