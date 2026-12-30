package com.catalinacouderc.restauranteval.model

class ItemMesa(val itemMenu: ItemMenu, var cantidad: Int) { //var: debido a que la cantidad de platos varía por pedido

    //Subtotal: precio unitario por cantidad
    fun calcularSubtotal(): Int {
        return itemMenu.precio * cantidad}
}