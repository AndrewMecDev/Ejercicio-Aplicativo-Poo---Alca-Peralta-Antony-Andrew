package dota2

// Clase base para todos los héroes
open class Heroe(
    val nombre: String,
    val tipo: String, // "Fuerza", "Agilidad" o "Inteligencia"
    var nivel: Int = 1
) {
    // Propiedades básicas
    var vida: Int = 100
    var mana: Int = 50
    var experiencia: Int = 0

    // Lista de habilidades
    val habilidades = mutableListOf<Habilidad>()

    // Bloque de inicialización
    init {
        println("¡$nombre ($tipo) ha sido creado!")
        // Configurar stats según tipo
        when (tipo) {
            "Fuerza" -> {
                vida = 150
                mana = 30
            }
            "Agilidad" -> {
                vida = 120
                mana = 60
            }
            "Inteligencia" -> {
                vida = 100
                mana = 100
            }
        }
    }

    // Método para aprender habilidad
    fun aprenderHabilidad(habilidad: Habilidad) {
        habilidades.add(habilidad)
        println("$nombre aprendió: ${habilidad.nombre}")
    }

    // Método para usar habilidad
    fun usarHabilidad(nombreHabilidad: String) {
        val habilidad = habilidades.find { it.nombre == nombreHabilidad }
        if (habilidad != null) {
            habilidad.usar()
        } else {
            println("$nombre no conoce la habilidad: $nombreHabilidad")
        }
    }

    // Método para subir de nivel
    open fun subirNivel() {
        nivel++
        experiencia = 0
        vida += 20
        mana += 10
        println("¡$nombre subió al nivel $nivel!")
    }

    // Método para mostrar información
    fun mostrarInfo() {
        println("""
            === $nombre ===
            Tipo: $tipo
            Nivel: $nivel
            Vida: $vida
            Mana: $mana
            Experiencia: $experiencia
            Habilidades: ${habilidades.joinToString { it.nombre }}
        """.trimIndent())
    }
}

// Subclase para héroe de Fuerza
class HeroeFuerza(nombre: String) : Heroe(nombre, "Fuerza") {
    // Los héroes de fuerza ganan más vida por nivel
    override fun subirNivel() {
        super.subirNivel()
        vida += 10 // Bonus extra de vida
        println("¡Bonus de fuerza! +10 vida extra")
    }
}

// Subclase para héroe de Agilidad
class HeroeAgilidad(nombre: String) : Heroe(nombre, "Agilidad") {
    // Héroes de agilidad son más rápidos para ganar experiencia
    fun ganarExperiencia(cantidad: Int) {
        experiencia += cantidad * 2 // Doble experiencia
        println("$nombre ganó ${cantidad * 2} de experiencia")
    }
}

// Subclase para héroe de Inteligencia
class HeroeInteligencia(nombre: String) : Heroe(nombre, "Inteligencia") {
    // Héroes de inteligencia recuperan mana más rápido
    fun recuperarMana() {
        mana += 15
        println("$nombre recuperó 15 de mana")
    }
}
