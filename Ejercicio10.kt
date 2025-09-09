fun main() {
    print("Ingrese el numero de estudiantes: ")
    val M = readLine()!!.toInt()
    val C = Array(M) { DoubleArray(6) }

    // Leer notas
    for (i in 0 until M) {
        println("Ingrese las 6 notas del estudiante ${i+1}:")
        for (j in 0 until 6) {
            C[i][j] = readLine()!!.toDouble()
        }
    }

    // a) Promedio por estudiante
    println("\nPromedio de cada estudiante:")
    for (i in 0 until M) {
        val promedio = C[i].average()
        println("Estudiante ${i+1}: $promedio")
    }

    // b, c, d) Por materia
    val aprobados = IntArray(6)
    val reprobados = IntArray(6)
    val sumaMateria = DoubleArray(6)

    for (j in 0 until 6) {
        for (i in 0 until M) {
            val nota = C[i][j]
            sumaMateria[j] += nota
            if (nota >= 3.0) aprobados[j]++ else reprobados[j]++
        }
    }

    println("\nResultados por materia:")
    for (j in 0 until 6) {
        val promedio = sumaMateria[j] / M
        println("Materia ${j+1}: Aprobados=${aprobados[j]}, Reprobados=${reprobados[j]}, Promedio=$promedio")
    }
}
