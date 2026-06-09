package com.example.appunidad01

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class appCotizacion : AppCompatActivity() {
    private lateinit var txtCliente: TextView
    private lateinit var txtFolio: TextView
    private lateinit var txtDescripcion: EditText
    private lateinit var txtPrecio: EditText
    private lateinit var txtPorcentaje: EditText
    private lateinit var rdb12: RadioButton
    private lateinit var rdb24: RadioButton
    private lateinit var rdb36: RadioButton
    private lateinit var rdb48: RadioButton
    private lateinit var txtPagoInicial: TextView
    private lateinit var txtTotalFin: TextView
    private lateinit var txtPagoMensual: TextView
    private lateinit var btnCalcular: Button
    private lateinit var btnLimpiar: Button
    private lateinit var btnCerrar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_app_cotizacion)
        iniciarComponentes()
        eventosClick()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    fun iniciarComponentes(){
        txtCliente = findViewById<TextView>(R.id.txtCliente)
        txtFolio = findViewById<TextView>(R.id.txtFolio)
        txtDescripcion = findViewById<EditText>(R.id.txtDescripcion)
        txtPrecio = findViewById<EditText>(R.id.txtPrecio)
        txtPorcentaje = findViewById<EditText>(R.id.txtPorcentaje)
        txtPagoInicial = findViewById<TextView>(R.id.txtPagoInicial)
        txtTotalFin = findViewById<TextView>(R.id.txtTotalFin)
        txtPagoMensual = findViewById<TextView>(R.id.txtPagoMensual)
        rdb12 = findViewById<RadioButton>(R.id.rdb12)
        rdb24 = findViewById<RadioButton>(R.id.rdb24)
        rdb36 = findViewById<RadioButton>(R.id.rdb36)
        rdb48 = findViewById<RadioButton>(R.id.rdb48)
        btnCalcular = findViewById<Button>(R.id.btnCalcular)
        btnLimpiar = findViewById<Button>(R.id.btnLimpiar)
        btnCerrar = findViewById<Button>(R.id.btnCerrar)

        val strCliente: String = intent.getStringExtra("cliente").toString()
        txtCliente.text = strCliente

        val folio: Int = kotlin.math.abs(Cotizacion().generaFolio())
        txtFolio.text = "Folio : " + folio.toString()
    }

    fun eventosClick(){
        btnCalcular.setOnClickListener {
            val cotizacion = Cotizacion()

            if(txtDescripcion.text.toString().contentEquals("") ||
                txtPrecio.text.toString().contentEquals("") ||
                txtPorcentaje.text.toString().contentEquals("")){
                Toast.makeText(this, "Falto capturar algun dato", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            cotizacion.descripcion = txtDescripcion.text.toString()
            cotizacion.precio = txtPrecio.text.toString().toFloat()
            cotizacion.porPagInicial = txtPorcentaje.text.toString().toFloat()

            if(rdb12.isChecked) cotizacion.plazos = 12
            if(rdb24.isChecked) cotizacion.plazos = 24
            if(rdb36.isChecked) cotizacion.plazos = 36
            if(rdb48.isChecked) cotizacion.plazos = 48

            txtPagoInicial.text = "Pago Inicial: $" + String.format("%.2f", cotizacion.calcularPagoInicial())
            txtTotalFin.text = "Total Financiar: $" + String.format("%.2f", cotizacion.calcularTotalFin())
            txtPagoMensual.text = "Pago Mensual: $" + String.format("%.2f", cotizacion.calcularPagoMensual())
        }

        btnLimpiar.setOnClickListener {
            txtDescripcion.setText("")
            txtPrecio.setText("")
            txtPorcentaje.setText("")
            txtPagoInicial.text = "Pago Inicial: $0.00"
            txtTotalFin.text = "Total Financiar: $0.00"
            txtPagoMensual.text = "Pago Mensual: $0.00"
            rdb12.isChecked = true
        }

        btnCerrar.setOnClickListener {
            finish()
        }
    }
}