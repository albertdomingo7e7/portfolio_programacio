package org.example


class Persona {
    private var dni: String = ""
    private var nombre: String = ""
    private var apellido: String = ""
    private var edad: Int = 0
    private var estadoCivil: Boolean = false


    constructor(){}

    constructor(nombre: String, apellido: String) : this() {
        this.nombre = nombre
        this.apellido = apellido
    }

    constructor(dni: String, nombre: String, apellido: String, edad: Int, estadoCivil: Boolean) : this(nombre, apellido) {
        this.dni = dni
        this.edad = edad
        this.estadoCivil = estadoCivil

    }









    fun aniversari() {
        this.edad++
    }

    fun casament() {
        this.estadoCivil = true
    }

    fun divorci() {
        this.estadoCivil = false
    }

    override fun toString(): String {
        val estado = if(estadoCivil) "Casado" else "Soltero"
        return "$dni,$nombre,$apellido,$edad,$estado"
    }

}