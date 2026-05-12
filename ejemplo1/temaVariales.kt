fun main(){
    val Saludo: String = "Hola" //inmutable
    val nombre: String = "kotlin" //mutable
    println("$Saludo, $nombre!!!")

    println("Ingresa el primer numero")
    val num1 = readln().toInt()

    println("Ingresa el segundo numero")
    val num2 = readln().toInt()

    val res = num1 + num2

    println("La suma es: $res")

}