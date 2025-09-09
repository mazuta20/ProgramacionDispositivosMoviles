fun main() {
    // Leer dimensiones
    print("Ingrese numero de filas (N): ")
    val n = readLine()!!.toInt()
    print("Ingrese numero de columnas (M): ")
    val m = readLine()!!.toInt()

    // Crear matriz original
    val matriz = Array(n) { IntArray(m) }

    // Llenar matriz
    println("Ingrese los elementos de la matriz:")
    for (i in 0 until n) {
        for (j in 0 until m) {
            print("Elemento [$i][$j]: ")
            matriz[i][j] = readLine()!!.toInt()
        }
    }

    // Mostrar matriz original
    println("\nMatriz original:")
    for (fila in matriz) println(fila.joinToString(" "))

    // a) Eliminar fila
    print("\nIngrese la fila a eliminar (0..${n-1}): ")
    val filaEliminar = readLine()!!.toInt()
    if (filaEliminar in 0 until n) {
        val nuevaMatriz = matriz.filterIndexed { index, _ -> index != filaEliminar }.toTypedArray()
        println("\nMatriz sin la fila $filaEliminar:")
        for (fila in nuevaMatriz) println(fila.joinToString(" "))
    }

    // b) Eliminar columna
    print("\nIngrese la columna a eliminar (0..${m-1}): ")
    val colEliminar = readLine()!!.toInt()
    if (colEliminar in 0 until m) {
        val nuevaMatriz = Array(n) { i ->
            IntArray(m - 1) { j ->
                if (j < colEliminar) matriz[i][j] else matriz[i][j + 1]
            }
        }
        println("\nMatriz sin la columna $colEliminar:")
        for (fila in nuevaMatriz) println(fila.joinToString(" "))
    }

    // c) Insertar nueva fila
    print("\nIngrese la posicion para insertar la nueva fila (0..$n): ")
    val posFila = readLine()!!.toInt()
    if (posFila in 0..n) {
        val nuevaMatriz = Array(n + 1) { IntArray(m) }
        for (i in 0 until posFila) nuevaMatriz[i] = matriz[i].clone()
        println("Ingrese los elementos de la nueva fila:")
        for (j in 0 until m) {
            print("Elemento [$posFila][$j]: ")
            nuevaMatriz[posFila][j] = readLine()!!.toInt()
        }
        for (i in posFila until n) nuevaMatriz[i + 1] = matriz[i].clone()
        println("\nMatriz con fila insertada en $posFila:")
        for (fila in nuevaMatriz) println(fila.joinToString(" "))
    }

    // d) Insertar nueva columna
    print("\nIngrese la posicion para insertar la nueva columna (0..$m): ")
    val posCol = readLine()!!.toInt()
    if (posCol in 0..m) {
        val nuevaMatriz = Array(n) { IntArray(m + 1) }
        for (i in 0 until n) {
            for (j in 0 until posCol) nuevaMatriz[i][j] = matriz[i][j]
            print("Elemento [$i][$posCol]: ")
            nuevaMatriz[i][posCol] = readLine()!!.toInt()
            for (j in posCol until m) nuevaMatriz[i][j + 1] = matriz[i][j]
        }
        println("\nMatriz con columna insertada en $posCol:")
        for (fila in nuevaMatriz) println(fila.joinToString(" "))
    }
}
