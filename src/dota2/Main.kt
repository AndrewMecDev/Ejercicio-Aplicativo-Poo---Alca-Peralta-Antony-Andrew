package dota2

fun main() {
    println("=== SISTEMA DE HÉROES DOTA 2 ===")

    // Crear héroes de diferentes tipos
    val axe = HeroeFuerza("Axe")
    val phantom = HeroeAgilidad("Phantom Assassin")
    val crystal = HeroeInteligencia("Crystal Maiden")

    println("\n--- Creando habilidades ---")

    // Crear habilidades
    val berserkCall = HabilidadActiva(
        "Berserker's Call",
        "Axe obliga a enemigos a atacarlo",
        50,
    )

    val blur = HabilidadPasiva(
        "Blur",
        "Phantom se vuelve escurridiza"
    )

    val frostbite = HabilidadActiva(
        "Frostbite",
        "Crystal congela al enemigo",
        80,
    )

    // Enseñar habilidades a los héroes
    axe.aprenderHabilidad(berserkCall)
    phantom.aprenderHabilidad(blur)
    crystal.aprenderHabilidad(frostbite)

    println("\n--- Usando habilidades ---")

    // Usar habilidades
    axe.usarHabilidad("Berserker's Call")
    phantom.usarHabilidad("Blur")
    crystal.usarHabilidad("Frostbite")

    println("\n--- Subiendo de nivel ---")

    // Subir de nivel
    axe.subirNivel()
    phantom.subirNivel()
    crystal.subirNivel()

    println("\n--- Mostrando información ---")

    // Mostrar información de héroes
    axe.mostrarInfo()
    println()
    phantom.mostrarInfo()
    println()
    crystal.mostrarInfo()

    println("\n--- Características especiales ---")

    // Usar métodos especiales de cada subclase
    phantom.ganarExperiencia(50)
    crystal.recuperarMana()

    println("\n--- Probando polimorfismo ---")

    // Lista de diferentes tipos de héroes
    val heroes = listOf(axe, phantom, crystal)

    heroes.forEach { heroe ->
        println("${heroe.nombre} es de tipo: ${heroe.tipo}")
    }
}


