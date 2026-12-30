package com.catalinacouderc.restauranteval.model

//Contar los platos y calcular los montos
class CuentaMesa(val mesa: Int) {
    private val _items = mutableListOf<ItemMesa>() //Lista de platos pedidos
    var aceptaPropina: Boolean = true //true si el cliente desea agregar la propina (controlada por el switch)

    //Agrega cada platillo del menú con su cantidad pedida
    fun agregarItem(itemMenu: ItemMenu, cantidad: Int) { agregarItem(ItemMesa(itemMenu, cantidad))}
    fun agregarItem(itemMesa: ItemMesa) { _items.add(itemMesa)} //Agrega un nuevo pedido a la mesa

    //Suma los subtotales, valor de "Comida"
    fun calcularTotalSinPropina(): Int {
        var total = 0
        for (item in _items) {
            total += item.calcularSubtotal()
        }
        return total
    }

    //Propina 10%, si no se desea agregar será 0
    fun calcularPropina(): Int {
        return if (aceptaPropina) calcularTotalSinPropina() / 10 else 0
    }

    //TOTAL a pagar
    fun calcularTotalConPropina(): Int {
        return calcularTotalSinPropina() + calcularPropina()
    }
}