fun main() {
    val cursoProgramacion = Curso("Programación en Kotlin")

    // Crear estudiantes y agregar notas
    val e1 = Estudiantes("Ana García").apply {
        agregarNota(95.0); agregarNota(92.0); agregarNota(98.0)
    }
    val e2 = Estudiantes("Luis Pérez").apply {
        agregarNota(70.0); agregarNota(65.0); agregarNota(55.0)
    }
    val e3 = Estudiantes("Marta Díaz").apply {
        agregarNota(40.0); agregarNota(50.0); agregarNota(30.0)
    }
    val e4 = Estudiantes("Carlos Ruiz").apply {
        agregarNota(85.0); agregarNota(90.0); agregarNota(88.0)
    }

    // Agregar al curso
    cursoProgramacion.agregarEstudiante(e1)
    cursoProgramacion.agregarEstudiante(e2)
    cursoProgramacion.agregarEstudiante(e3)
    cursoProgramacion.agregarEstudiante(e4)

    // Generar reporte
    cursoProgramacion.generarReporte()
}