fun main() {

    val producto1 = Producto("Tortrix", 1.0, 20, 50)
    val producto2 = Producto("Paleta", 1.50, 30, 50)
    val producto3 = Producto("Chocolate", 3.0, 40, 50)

    producto1.abastecer(5)
    producto2.abastecer(8)
    producto3.abastecer(10)
}