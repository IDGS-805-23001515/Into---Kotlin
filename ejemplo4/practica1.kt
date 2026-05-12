fun main(){
    var diametro: Double

    do{
        println("Ingrese el diametro de la tuberia")
        diametro = readln().toDouble()

        if(diametro <= 0){
            println("El valor ingresado debe ser mayor a cero")
        }

    } while(diametro <= 0)
        println("EL valor ingresado es correcto: $diametro")
    
}0