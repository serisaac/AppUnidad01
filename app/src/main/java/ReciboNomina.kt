package com.example.appunidad01

class ReciboNomina {
    var numRecibo: Int = 0
    var nombre: String = ""
    var horasTrabNormal: Float = 0.0f
    var horasTrabExtras: Float = 0.0f
    var puesto: Int = 0
    var impuestoPorc: Float = 0.0f

    constructor(){
        this.numRecibo = 0
        this.nombre = ""
        this.horasTrabNormal = 0.0f
        this.horasTrabExtras = 0.0f
        this.puesto = 0
        this.impuestoPorc = 0.0f
    }

    fun calcularSubtotal(): Float {
        var pagoBase: Float = 200.0f
        when(puesto){
            1 -> pagoBase = pagoBase + pagoBase * 0.20f
            2 -> pagoBase = pagoBase + pagoBase * 0.50f
            3 -> pagoBase = pagoBase + pagoBase * 1.00f
        }
        return pagoBase * horasTrabNormal + horasTrabExtras * pagoBase * 2
    }

    fun calcularImpuesto(): Float {
        return calcularSubtotal() * 0.16f
    }

    fun calcularTotal(): Float {
        return calcularSubtotal() - calcularImpuesto()
    }
}