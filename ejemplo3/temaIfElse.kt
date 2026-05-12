fun main(){
    println("Ingresa el sueldo del empleado")
    val sueldo = readln().toDouble()
    if(sueldo > 300){
        println("Paga impuesto")

    } 
    else 
    
        println("No paga impuesto")
    
    /*
    
    >, <, <=, >=, ==, !=

    +, -, *, /, %
  
    */

    val a = 3
    val b = 10

    val mayor = if (a > b) a else b
    println("El numero mayor entre $a y $b es $mayor")
    
}