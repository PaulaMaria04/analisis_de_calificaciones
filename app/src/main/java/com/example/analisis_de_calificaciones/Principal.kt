package com.example.analisis_de_calificaciones

fun main(){
    //Crear un objeto
    val calificaciones= AnalizadorCalificaciones()
    //Capturacion de las calificaciones a traves de un ciclo for
    println("Captura las calificaciones")
    for(c in 1..7){
        println("captura las calificaciones : ${c}")
        val calificacion=readln().toFloat()
        calificaciones.AgregarCalificacion(calificacion)
    }

    //salida de  los datos

    calificaciones.ImprimirCalificacion()
    println("Promedio: ")
    calificaciones.CalcularPromedio()

    println("Aprobadas: ")
    calificaciones.ContarAprobadas()
    println("Reprobadas: ")
    calificaciones.ContarReprobadas()
    println("Calificacion Maxima: ")
    calificaciones.ObtenerCalificacionMaxima()
    println("Calificacion Minima: ")
    calificaciones.ObtenerCalificacionMinima()


}