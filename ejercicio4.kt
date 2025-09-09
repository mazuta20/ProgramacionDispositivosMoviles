fun main() {
    // Leer dimensiones
    print("Ingrese número de filas (N): ")
    val n = readLine()!!.toInt()

    print("Ingrese número de columnas (M): ")
    val m = readLine()!!.toInt()

    // Crear la matriz
    val matriz = Array(n) { IntArray(m) }

    // Llenar la matriz con datos ingresados por el usuario
    println("Ingrese los elementos de la matriz:")
    for (i in 0 until n) {
        for (j in 0 until m) {
            print("Elemento [$i][$j]: ")
            matriz[i][j] = readLine()!!.toInt()
        }
    }

    // Mostrar matriz original
    println("\nMatriz ingresada:")
    for (fila in matriz) {
        println(fila.joinToString(" "))
    }

    // a) Verificar si es cuadrada
    if (n == m) {
        println("\nLa matriz es cuadrada.")
    } else {
        println("\nLa matriz NO es cuadrada.")
    }

    // b) Promedio de todos los números
    var sumaTotal = 0
    var cantidad = n * m
    for (i in 0 until n) {
        for (j in 0 until m) {
            sumaTotal += matriz[i][j]
        }
    }
    val promedioTotal = sumaTotal.toDouble() / cantidad
    println("Promedio total de la matriz: $promedioTotal")

    // c) Promedio por fila
    println("\nPromedio por fila:")
    for (i in 0 until n) {
        val sumaFila = matriz[i].sum()
        val promedioFila = sumaFila.toDouble() / m
        println("Fila $i: $promedioFila")
    }

    // d) Promedio por columna
    println("\nPromedio por columna:")
    for (j in 0 until m) {
        var sumaColumna = 0
        for (i in 0 until n) {
            sumaColumna += matriz[i][j]
        }
        val promedioColumna = sumaColumna.toDouble() / n
        println("Columna $j: $promedioColumna")
    }
}
