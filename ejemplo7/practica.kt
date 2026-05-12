fun main() {
    var opcion = 0

    while (opcion != 5) {
        println("\n--- MENÚ ---")
        println("1. Cuadrado")
        println("2. Rectángulo")
        println("3. Rombo")
        println("4. Trapecio")
        println("5. Salir")
        print("Elige una opción: ")

        opcion = readln().toInt()

        if (opcion == 1) areaCuadrado()
        if (opcion == 2) areaRectangulo()
        if (opcion == 3) areaRombo()
        if (opcion == 4) areaTrapecio()
    }
    
    println("Programa   Q terminado.")
}

fun areaCuadrado() {
    print("Lado: ")
    val lado = readln().toDouble()
    println("Resultado: ${lado * lado}")
}

fun areaRectangulo() {
    print("Base: ")
    val base = readln().toDouble()
    print("Altura: ")
    val altura = readln().toDouble()
    println("Resultado: ${base * altura}")
}

fun areaRombo() {
    print("Diagonal mayor: ")
    val dMayor = readln().toDouble()
    print("Diagonal menor: ")
    val dMenor = readln().toDouble()
    println("Resultado: ${(dMayor * dMenor) / 2}")
}

fun areaTrapecio() {
    print("Base mayor: ")
    val bMayor = readln().toDouble()
    print("Base menor: ")
    val bMenor = readln().toDouble()
    print("Altura: ")
    val altura = readln().toDouble()
    println("Resultado: ${((bMayor + bMenor) * altura) / 2}")
}