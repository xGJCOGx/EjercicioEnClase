data class Inventario(val producto: String){

    fun agregarProducto(producto: Producto): Producto {

        return TODO("Provide the return value")
    }

    fun productoEnAlerta(): List<Producto>{

        return TODO("Provide the return value")
    }

    fun valorTotalInventario(): String {

        var totalProducto = producto + producto
        return totalProducto
    }

    fun reportar(){
        println("Producto: $producto")
    }
}