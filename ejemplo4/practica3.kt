fun main() {
    val claveCorrecta = "1234"
    var intentos = 0
    var accesoConcedido = false

    while (intentos < 3 && !accesoConcedido) {
        print("Ingrese clave de seguridad: ")
        val entrada = readln()
        
        if (entrada == claveCorrecta) {
            accesoConcedido = true
            println("Acceso concedido al PLC.")
        } else {
            intentos++
            println("Clave incorrecta. Intentos fallidos: $intentos/3")
        }
    }

    if (!accesoConcedido) {
        println("SISTEMA BLOQUEADO. Demasiados intentos fallidos.")
    }
}