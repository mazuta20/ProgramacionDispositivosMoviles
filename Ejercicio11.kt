import android.annotation.SuppressLint

@SuppressLint("DefaultLocale")
fun main() {
    print("Ingrese la cantidad de empleados: ")
    val N = readLine()!!.toInt()

    val empleados = Array(N) { IntArray(3) } // [codigo, horasNormales, horasExtras]

    for (i in 0 until N) {
        println("\nEmpleado ${i + 1}:")
        print("Código del empleado: ")
        empleados[i][0] = readLine()!!.toInt()

        print("Horas normales trabajadas: ")
        empleados[i][1] = readLine()!!.toInt()

        print("Horas extras trabajadas: ")
        empleados[i][2] = readLine()!!.toInt()
    }

    val tarifaNormal = 2350
    val tarifaExtra = 3500


    println(String.format("%-6s %-8s %-10s %-8s %-10s %-10s",
        "Cod", "HorasN", "\$HorasN", "HorasE", "\$HorasE", "Total"))

    for (i in 0 until N) {
        val codigo = empleados[i][0]
        val horasNormales = empleados[i][1]
        val horasExtras = empleados[i][2]

        val pagoNormal = horasNormales * tarifaNormal
        val pagoExtra = horasExtras * tarifaExtra
        val total = pagoNormal + pagoExtra

        println(String.format("%-6d %-8d %-10d %-8d %-10d %-10d",
            codigo, horasNormales, pagoNormal, horasExtras, pagoExtra, total))
    }

}
