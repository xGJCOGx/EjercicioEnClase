class Estudiantes(val nombre: String) {
    val notas: MutableList<Double> = mutableListOf()

    fun agregarNota(nota: Double) {
        if (nota in 0.0..100.0) {
            notas.add(nota)
        } else {
            println("Error: La nota $nota para $nombre no es válida (debe estar entre 0 y 100).")
        }
    }

    fun promedio(): Double = if (notas.isNotEmpty()) notas.average() else 0.0

    fun notaMasAlta(): Double = notas.maxOrNull() ?: 0.0

    fun notaMasBaja(): Double = notas.minOrNull() ?: 0.0

    fun obtenerNivel(): String {
        val p = promedio()
        return when {
            p >= 90 -> "Excelente"
            p >= 60 -> "Aprobado"
            else -> "Reprobado"
        }
    }
}