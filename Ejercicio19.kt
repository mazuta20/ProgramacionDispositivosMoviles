fun main() {
    print("Ingrese N (impar y > 3): ")
    val N = readLine()?.trim()?.toIntOrNull() ?: run {
        println("Entrada inválida"); return
    }
    if (N % 2 == 0 || N <= 3) {
        println("Error: N debe ser impar y mayor que 3"); return
    }

    val A = Array(N) { IntArray(N) { 0 } }

    var x = N / 2
    var y = N / 2
    var valor = 1
    A[x][y] = valor

    // orden correcto: derecha, abajo, izquierda, arriba
    val dx = intArrayOf(0, 1, 0, -1)
    val dy = intArrayOf(1, 0, -1, 0)

    var paso = 1
    var dir = 0

    while (valor < N * N) {
        for (r in 0 until 2) { // dos veces por cada paso
            for (p in 0 until paso) {
                if (valor >= N * N) break
                x += dx[dir]
                y += dy[dir]
                valor++
                A[x][y] = valor
            }
            dir = (dir + 1) % 4
        }
        paso++
    }

    for (i in 0 until N) {
        println(A[i].joinToString(" "))
    }
}
