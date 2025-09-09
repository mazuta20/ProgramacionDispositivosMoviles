fun main() {
    // Leer número de sucursales
    print("Ingrese el numero de sucursales (N): ")
    val n = readLine()!!.toInt()

    val meses = 12
    val ventas = Array(n) { IntArray(meses) }

    // Llenar la matriz de ventas
    println("\nIngrese las ventas de cada sucursal (12 meses):")
    for (i in 0 until n) {
        println("Sucursal ${i + 1}:")
        for (j in 0 until meses) {
            print("Mes ${j + 1}: ")
            ventas[i][j] = readLine()!!.toInt()
        }
    }

    // Mostrar matriz de ventas
    println("\nMatriz de ventas (sucursales x meses):")
    for (i in 0 until n) {
        println(ventas[i].joinToString(" "))
    }

    // a) Total de ventas de la compañía
    var totalCompania = 0
    for (i in 0 until n) {
        totalCompania += ventas[i].sum()
    }
    println("\nTotal de ventas de la compania: $totalCompania")

    // b) Total de ventas por sucursal
    println("\nTotal de ventas por sucursal:")
    for (i in 0 until n) {
        val totalSucursal = ventas[i].sum()
        println("Sucursal ${i + 1}: $totalSucursal")
    }

    // c) Sucursal que más vendió
    var mejorSucursal = 0
    var maxVentas = ventas[0].sum()
    for (i in 1 until n) {
        val totalSucursal = ventas[i].sum()
        if (totalSucursal > maxVentas) {
            maxVentas = totalSucursal
            mejorSucursal = i
        }
    }
    println("\nLa sucursal que mas vendio fue la ${mejorSucursal + 1} con $maxVentas ventas")

    // d) Mes que menos vendió la compañía
    var mesMenos = 0
    var minVentas = Int.MAX_VALUE
    for (j in 0 until meses) {
        var totalMes = 0
        for (i in 0 until n) {
            totalMes += ventas[i][j]
        }
        if (totalMes < minVentas) {
            minVentas = totalMes
            mesMenos = j
        }
    }
    println("El mes que menos vendio la companía fue el mes ${mesMenos + 1} con $minVentas ventas")
}
