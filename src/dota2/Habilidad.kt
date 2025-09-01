package dota2

// Interfaz para habilidades
interface Habilidad {
    val nombre: String
    val descripcion: String
    fun usar()
}

// Habilidad activa con costo de mana
class HabilidadActiva(
    override val nombre: String,
    override val descripcion: String,
    val costoMana: Int,
) : Habilidad {

    override fun usar() {
        println("Usando habilidad: $nombre")
        println("Descripción: $descripcion")
        println("Cuesta $costoMana de mana")
    }
}

// Habilidad pasiva sin costo
class HabilidadPasiva(
    override val nombre: String,
    override val descripcion: String
) : Habilidad {

    override fun usar() {
        println("Habilidad pasiva activa: $nombre")
        println("Efecto: $descripcion")
    }
}
