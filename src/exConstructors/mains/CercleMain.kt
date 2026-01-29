import exConstructors.classesConstructors.Cercle

fun main() {

    var cercle: Cercle? = null
    var opcio: Int

    do {
        println("\n--- MENÚ ---")
        println("1.- Crear un cercle d'un radi determinat i d'un color determinat")
        println("2.- Crear un cercle d'un radi determinat")
        println("3.- Mostrar últim cercle creat")
        println("4.- Mostrar perímetre últim cercle creat")
        println("5.- Mostrar àrea últim cercle creat")
        println("6.- Sortir")
        print("Escull una opció: ")

        opcio = readLine()!!.toInt()

        when (opcio) {
            1 -> {
                print("Introdueix el radi: ")
                val radi = readLine()!!.toDouble()
                print("Introdueix el color: ")
                val color = readLine()!!
                cercle = Cercle(radi, color)
                println("Cercle creat correctament.")
            }

            2 -> {
                print("Introdueix el radi: ")
                val radi = readLine()!!.toDouble()
                cercle = Cercle(radi)
                println("Cercle creat correctament.")
            }

            3 -> {
                if (cercle != null) {
                    println(cercle)
                } else {
                    println("Encara no s'ha creat cap cercle.")
                }
            }

            4 -> {
                if (cercle != null) {
                    println("Perímetre: ${cercle.perimetre()}")
                } else {
                    println("Encara no s'ha creat cap cercle.")
                }
            }

            5 -> {
                if (cercle != null) {
                    println("Àrea: ${cercle.area()}")
                } else {
                    println("Encara no s'ha creat cap cercle.")
                }
            }

            6 -> println("Sortint del programa...")

            else -> println("Opció no vàlida.")
        }

    } while (opcio != 6)
}


