fun main() {
    // Leer dimensiones de la matriz
    print("Ingrese número de filas (A): ")
    val filas = readLine()!!.toInt()

    print("Ingrese número de columnas (B): ")
    val columnas = readLine()!!.toInt()

    // Crear la matriz
    val matriz = Array(filas) { IntArray(columnas) }

    // Llenar la matriz con datos ingresados por el usuario
    println("Ingrese los elementos de la matriz:")
    for (i in 0 until filas) {
        for (j in 0 until columnas) {
            print("Elemento [$i][$j]: ")
            matriz[i][j] = readLine()!!.toInt()
        }
    }

    // Crear la transpuesta (columnas pasan a ser filas)
    val transpuesta = Array(columnas) { IntArray(filas) }
    for (i in 0 until filas) {
        for (j in 0 until columnas) {
            transpuesta[j][i] = matriz[i][j]
        }
    }

    // Mostrar matriz original
    println("\nMatriz original:")
    for (fila in matriz) {
        println(fila.joinToString(" "))
    }

    // Mostrar matriz transpuesta
    println("\nMatriz transpuesta:")
    for (fila in transpuesta) {
        println(fila.joinToString(" "))
    }
}
