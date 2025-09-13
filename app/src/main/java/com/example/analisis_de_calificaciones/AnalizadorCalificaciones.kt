package com.example.analisis_de_calificaciones

class AnalizadorCalificaciones {
    var calificaciones = mutableListOf<Float>()

    fun AgregarCalificacion(calificacion: Float) {
        calificaciones.add(calificacion)
    }


    fun ImprimirCalificacion() {
        println("Las calificaciones son: ")

        for (i in 1..calificaciones.size) {
            println("La calificacion : ${i} es :${calificaciones[i - 1]}")
        }
    }
    fun ContarReprobadas(){
        var reprobadas: Int=0
        for(i in calificaciones){
            if(i<7.0F){
                reprobadas++
            }
        }
        println("La cantidad de calificaciones reprobadas es : ${reprobadas}")
    }
    fun ContarAprobadas(){
        var aprobadas: Int=0
        for(i in calificaciones){
            if(i>=7.0F){
                aprobadas++
            }
        }
        println("La cantidad de calificaciones aprobadas es : ${aprobadas}")
    }
    fun CalcularPromedio(){
        var cal=calificaciones.average()
        var calificacion=String.format("%.2f",cal)
        println("El promedio es : ${calificacion}")
    }

    fun ObtenerCalificacionMaxima(){
        var maxima=calificaciones.maxOrNull()
        println("La calificacion maxima es : ${maxima}")

    }
    fun ObtenerCalificacionMinima(){
        var minima=calificaciones.minOrNull()
        println("La calificacion minima es : ${minima}")
    }
}