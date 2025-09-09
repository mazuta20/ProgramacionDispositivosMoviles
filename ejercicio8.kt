fun main() {
    // Leer dimensión de la matriz
    print("Ingrese el tamaño de la matriz cuadrada (N): ")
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

    // Mostrar la matriz original
    println("\nMatriz original:")
    for (fila in matriz) {
        println(fila.joinToString(" "))
    }

    // Reemplazar negativos y positivos directamente
    for (i in 0 until n) {
        for (j in 0 until n) {
            matriz[i][j] = if (matriz[i][j] < 0) 0 else 9
        }
    }

    // Mostrar la matriz modificada
    println("\nMatriz modificada:")
    for (fila in matriz) {
        println(fila.joinToString(" "))
    }
}
