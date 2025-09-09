fun main() {
    // Leer tamaño de la matriz
    print("Ingrese el tamaño de la matriz cuadrada (P): ")
    val n = readLine()!!.toInt()

    // Crear la matriz
    val matriz = Array(n) { IntArray(n) }

    // Llenar la matriz con datos del usuario
    println("Ingrese los elementos de la matriz:")
    for (i in 0 until n) {
        for (j in 0 until n) {
            print("Elemento [$i][$j]: ")
            matriz[i][j] = readLine()!!.toInt()
        }
    }

    // Mostrar matriz original
    println("\nMatriz original:")
    for (fila in matriz) {
        println(fila.joinToString(" "))
    }

    // 🔹 Diagonal principal
    println("\nDiagonal principal:")
    for (i in 0 until n) {
        print("${matriz[i][i]} ")
    }
    println()

    // 🔹 Diagonal secundaria
    println("\nDiagonal secundaria:")
    for (i in 0 until n) {
        print("${matriz[i][n - 1 - i]} ")
    }
    println()

    // 🔹 Triangular superior (i < j)
    println("\nTriangular superior:")
    for (i in 0 until n) {
        for (j in 0 until n) {
            if (i < j) print("${matriz[i][j]} ")
        }
    }
    println()

    // 🔹 Triangular inferior (i > j)
    println("\nTriangular inferior:")
    for (i in 0 until n) {
        for (j in 0 until n) {
            if (i > j) print("${matriz[i][j]} ")
        }
    }
    println()
}
