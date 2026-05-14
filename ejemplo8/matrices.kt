fun main(parametro: Array<String>) {
    val matriz1 = Array(3) { IntArray(3) }
    val matriz2 = Array(3) { IntArray(3) }
    val resultado = Array(3) { IntArray(3) }


    println("Matriz 1:")
    for (f in 0..2) {
        for (c in 0..2) {
            print("Ingrese valor [$f][$c]: ")
            matriz1[f][c] = readln().toInt()
        }
    }

    println("Matriz 2:")
    for (f in 0..2) {
        for (c in 0..2) {
            print("Ingrese valor [$f][$c]: ")
            matriz2[f][c] = readln().toInt()
        }
    }

    println("La suma de las matrices es:")
    for (f in 0..2) {
        for (c in 0..2) {
            resultado[f][c] = matriz1[f][c] + matriz2[f][c]
            print("${resultado[f][c]} ")
        }
        println()
    }
}