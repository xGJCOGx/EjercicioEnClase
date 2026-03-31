class Curso(val nombre: String) {
    val estudiantes: MutableList<Estudiantes> = mutableListOf()

    fun agregarEstudiante(estudiante: Estudiantes) {
        estudiantes.add(estudiante)
    }

    fun promedioGeneral(): Double =
        if (estudiantes.isNotEmpty()) estudiantes.map { it.promedio() }.average() else 0.0

    fun estudiantesAprobados(): List<Estudiantes> =
        estudiantes.filter { it.promedio() >= 60 }

    fun estudiantesReprobados(): List<Estudiantes> =
        estudiantes.filter { it.promedio() < 60 }

    fun mejorEstudiante(): Estudiantes? =
        estudiantes.maxByOrNull { it.promedio() }

    fun generarReporte() {
        println("--- REPORTE DEL CURSO: $nombre ---")
        println("Promedio General: ${"%.2f".format(promedioGeneral())}")
        println("Total de Estudiantes: ${estudiantes.size}")
        println("Aprobados: ${estudiantesAprobados().size} | Reprobados: ${estudiantesReprobados().size}")

        val mejor = mejorEstudiante()
        if (mejor != null) {
            println("Mejor Estudiante: ${mejor.nombre} (Promedio: ${"%.2f".format(mejor.promedio())})")
        }

        println("\nDetalle por Estudiante:")
        estudiantes.forEach { est ->
            println("- ${est.nombre}: Promedio: ${"%.2f".format(est.promedio())} | Nivel: ${est.obtenerNivel()} | Max: ${est.notaMasAlta()} | Min: ${est.notaMasBaja()}")
        }
        println("----------------------------------\n")
    }
}