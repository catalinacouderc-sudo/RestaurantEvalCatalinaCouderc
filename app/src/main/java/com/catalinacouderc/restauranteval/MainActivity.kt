package com.catalinacouderc.restauranteval

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.text.NumberFormat
import java.util.Locale
//Importar las clases del paquete model
import com.catalinacouderc.restauranteval.model.CuentaMesa
import com.catalinacouderc.restauranteval.model.ItemMenu
import com.catalinacouderc.restauranteval.model.ItemMesa
//Importar el EditText
import android.widget.EditText
//Importar el switch
import android.widget.Switch
//Importar TextChanged for event
import androidx.core.widget.doAfterTextChanged


class MainActivity : AppCompatActivity() {

    // Peso chileno -> NumberFormat en Android Developer y lo visto en ramos anteriores de Java
    private val formatoPesos = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("es-CL")).apply {
        maximumFractionDigits = 0
    }

    //Precios del menú, para modificar a futuro de ser necesario
    private val precioPastel = 12000
    private val precioCazuela = 10000

    //Objetos del Diagrama figura 2 de pauta evaluativa
    private val cuenta = CuentaMesa(1) //Solo se sirve una única mesa en el local
    private val pastel = ItemMesa(ItemMenu("Pastel de Choclo", precioPastel), 0)
    private val cazuela = ItemMesa(ItemMenu("Cazuela", precioCazuela), 0)

    override fun onCreate(savedInstanceState: Bundle?) { //onCreate: para registrar eventos requeridos en la pauta
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Agregar platos del menú a la cuenta de la mesa
        cuenta.agregarItem(pastel)
        cuenta.agregarItem(cazuela)

        //Return controles de XML
        val etPastel = findViewById<EditText>(R.id.etPastel) //Retorna el monto de los pasteles de choclo
        val etCazuela = findViewById<EditText>(R.id.etCazuela) //Retorna el monto de las cazuelas
        val switchPropina = findViewById<Switch>(R.id.switchPropina) //Retorna la propina

        //TextChanged event (recibe los objetos de la interface): actualizará el modelo cuando se cambien las cantidades.
        // Si es Null, la cantidad será 0
        etPastel.doAfterTextChanged {
            pastel.cantidad = it.toString().toIntOrNull() ?: 0
            actualizarPantalla()
        }
        etCazuela.doAfterTextChanged {
            cazuela.cantidad = it.toString().toIntOrNull() ?: 0
            actualizarPantalla()
        }

        //CheckedChange event: si se activa o no el switch de Propina
        switchPropina.setOnCheckedChangeListener { boton, isChecked ->
            cuenta.aceptaPropina = isChecked
            actualizarPantalla()
        }

        //Estado inicial de la pantalla
        cuenta.aceptaPropina = switchPropina.isChecked
        actualizarPantalla()
    }

    //Mostrar montos en la pantalla, como CLP
    private fun actualizarPantalla() {
        val tvPrecioPastel = findViewById<TextView>(R.id.tvPrecioPastel)
        val tvPrecioCazuela = findViewById<TextView>(R.id.tvPrecioCazuela)
        val tvMontoComida = findViewById<TextView>(R.id.tvMontoComida)
        val tvMontoPropina = findViewById<TextView>(R.id.tvMontoPropina)
        val tvMontoTotal = findViewById<TextView>(R.id.tvMontoTotal)

        tvPrecioPastel.text = formatoPesos.format(pastel.calcularSubtotal())
        tvPrecioCazuela.text = formatoPesos.format(cazuela.calcularSubtotal())
        tvMontoComida.text = formatoPesos.format(cuenta.calcularTotalSinPropina())
        tvMontoPropina.text = formatoPesos.format(cuenta.calcularPropina())
        tvMontoTotal.text = formatoPesos.format(cuenta.calcularTotalConPropina())
    }
}