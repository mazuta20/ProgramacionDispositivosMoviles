fun main() {
    // Leer dimensiones
    print("Ingrese numero de filas (N): ")
    val n = readLine()!!.toInt()

    print("Ingrese numero de columnas (M): ")
    val m = readLine()!!.toInt()

    // Crear matrices
    val matrizA = Array(n) { IntArray(m) }
    val matrizB = Array(n) { IntArray(m) }

    // Llenar matriz A
    println("Ingrese los elementos de la matriz A:")
    for (i in 0 until n) {
        for (j in 0 until m) {
            print("A[$i][$j]: ")
            matrizA[i][j] = readLine()!!.toInt()
        }
    }

    // Llenar matriz B
    println("Ingrese los elementos de la matriz B:")
    for (i in 0 until n) {
        for (j in 0 until m) {
            print("B[$i][$j]: ")
            matrizB[i][j] = readLine()!!.toInt()
        }
    }

    // a) Suma de matrices
    val suma = Array(n) { IntArray(m) }
    for (i in 0 until n) {
        for (j in 0 until m) {
            suma[i][j] = matrizA[i][j] + matrizB[i][j]
        }
    }

    // b) Multiplicación elemento a elemento (Hadamard)
    val multiplicacionElemento = Array(n) { IntArray(m) }
    for (i in 0 until n) {
        for (j in 0 until m) {
            multiplicacionElemento[i][j] = matrizA[i][j] * matrizB[i][j]
        }
    }

    // Mostrar resultados
    println("\nMatriz A:")
    for (fila in matrizA) println(fila.joinToString(" "))

    println("\nMatriz B:")
    for (fila in matrizB) println(fila.joinToString(" "))

    println("\nSuma de matrices:")
    for (fila in suma) println(fila.joinToString(" "))

    println("\nMultiplicación elemento a elemento:")
    for (fila in multiplicacionElemento) println(fila.joinToString(" "))
}
