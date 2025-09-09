fun main() {
    // Leer dimensiones
    print("Ingrese numero de filas (N): ")
    val n = readLine()!!.toInt()

    print("Ingrese numero de columnas (M): ")
    val m = readLine()!!.toInt()

    // Crear la matriz
    val matriz = Array(n) { IntArray(m) }

    // Llenar la matriz con datos ingresados por el usuario
    println("Ingrese los elementos de la matriz (0 o 1):")
    for (i in 0 until n) {
        for (j in 0 until m) {
            print("Elemento [$i][$j]: ")
            matriz[i][j] = readLine()!!.toInt()
        }
    }

    // Mostrar la matriz ingresada
    println("\nMatriz ingresada:")
    for (fila in matriz) {
        println(fila.joinToString(" "))
    }

    // Verificar condición de matriz rala
    var esRala = true

    // 1️⃣ Revisar filas
    for (i in 0 until n) {
        val cantidadDeUnos = matriz[i].count { it == 1 }
        if (cantidadDeUnos != 1) {
            esRala = false
            break
        }
    }

    // 2️⃣ Revisar columnas
    if (esRala) {
        for (j in 0 until m) {
            var cantidadDeUnos = 0
            for (i in 0 until n) {
                if (matriz[i][j] == 1) cantidadDeUnos++
            }
            if (cantidadDeUnos != 1) {
                esRala = false
                break
            }
        }
    }

    // Resultado final
    if (esRala) {
        println("\n La matriz es RALA.")
    } else {
        println("\n La matriz NO es rala.")
    }
}
