data class Producto(val nombre: String, val precio: Double, val cantidad: Int, val cantidadMinima: Int) {

    fun estaEnStockCritico() : Boolean {
        if (cantidad <= cantidadMinima)
            return true;
        return true
    }

    fun calcularValorTotal(): Double {
        return precio * cantidad
    }

    fun abastecer(unidades: Int):Boolean {

        return abastecer(unidades)
    }

    fun vender(unidades: Int):Boolean{
        if(estaEnStockCritico() > vender(unidades))
            return false
        return true;
    }
}