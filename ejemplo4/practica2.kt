fun main(){
    var carga = 0
    println("Iniciando carga, Bateria al $carga%")


    while(carga < 100){
    carga += 15
    if (carga > 100) carga = 100
    println("Cargando...$carga%")
    }

    println("Carga completa. Ciclo detenido")
}
