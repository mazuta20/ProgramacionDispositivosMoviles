fun main() {
    // Pedimos el tamaño de la matriz
    print("Ingrese número de filas (M): ")
    val m = readLine()!!.toInt()

    print("Ingrese número de columnas (N): ")
    val n = readLine()!!.toInt()

    // Creamos la matriz
    val matriz = Array(m) { IntArray(n) }

    // Llenamos la matriz con valores dados por el usuario
    println("Ingrese los elementos de la matriz:")
    for (i in 0 until m) {
        for (j in 0 until n) {
            print("Elemento [$i][$j]: ")
            matriz[i][j] = readLine()!!.toInt()
        }
    }

    // Pedimos el número K
    print("Ingrese el valor de K: ")
    val k = readLine()!!.toInt()

    // Multiplicamos cada elemento por K
    val matrizResultante = Array(m) { IntArray(n) }
    for (i in 0 until m) {
        for (j in 0 until n) {
            matrizResultante[i][j] = matriz[i][j] * k
        }
    }

    // Mostramos la matriz resultante
    println("\nMatriz resultante:")
    for (i in 0 until m) {
        for (j in 0 until n) {
            print("${matrizResultante[i][j]} ")
        }
        println()
    }
}
