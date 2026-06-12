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

class ReciboNominaActivity : AppCompatActivity() {
    private lateinit var lblNombre: TextView
    private lateinit var txtNumRecibo: EditText
    private lateinit var txtNombreRecibo: EditText
    private lateinit var txtHorasNormal: EditText
    private lateinit var txtHorasExtras: EditText
    private lateinit var rdbAuxiliar: RadioButton
    private lateinit var rdbAlbanil: RadioButton
    private lateinit var rdbIngObra: RadioButton
    private lateinit var txtSubtotal: EditText
    private lateinit var txtImpuesto: EditText
    private lateinit var txtTotal: EditText
    private lateinit var btnCalcular: Button
    private lateinit var btnLimpiar: Button
    private lateinit var btnRegresar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_recibo_nomina)
        iniciarComponentes()
        eventosClick()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    fun iniciarComponentes(){
        lblNombre = findViewById<TextView>(R.id.lblNombre)
        txtNumRecibo = findViewById<EditText>(R.id.txtNumRecibo)
        txtNombreRecibo = findViewById<EditText>(R.id.txtNombreRecibo)
        txtHorasNormal = findViewById<EditText>(R.id.txtHorasNormal)
        txtHorasExtras = findViewById<EditText>(R.id.txtHorasExtras)
        rdbAuxiliar = findViewById<RadioButton>(R.id.rdbAuxiliar)
        rdbAlbanil = findViewById<RadioButton>(R.id.rdbAlbanil)
        rdbIngObra = findViewById<RadioButton>(R.id.rdbIngObra)
        txtSubtotal = findViewById<EditText>(R.id.txtSubtotal)
        txtImpuesto = findViewById<EditText>(R.id.txtImpuesto)
        txtTotal = findViewById<EditText>(R.id.txtTotal)
        btnCalcular = findViewById<Button>(R.id.btnCalcular)
        btnLimpiar = findViewById<Button>(R.id.btnLimpiar)
        btnRegresar = findViewById<Button>(R.id.btnRegresar)

        val strNombre: String = intent.getStringExtra("nombre").toString()
        lblNombre.text = strNombre
    }

    fun eventosClick(){
        btnCalcular.setOnClickListener {
            if(txtNumRecibo.text.toString().contentEquals("") ||
                txtNombreRecibo.text.toString().contentEquals("") ||
                txtHorasNormal.text.toString().contentEquals("") ||
                txtHorasExtras.text.toString().contentEquals("")){
                Toast.makeText(this, R.string.strMensajeNomina, Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val recibo = ReciboNomina()
            recibo.numRecibo = txtNumRecibo.text.toString().toInt()
            recibo.nombre = txtNombreRecibo.text.toString()
            recibo.horasTrabNormal = txtHorasNormal.text.toString().toFloat()
            recibo.horasTrabExtras = txtHorasExtras.text.toString().toFloat()

            if(rdbAuxiliar.isChecked) recibo.puesto = 1
            if(rdbAlbanil.isChecked) recibo.puesto = 2
            if(rdbIngObra.isChecked) recibo.puesto = 3

            txtSubtotal.setText(String.format("%.2f", recibo.calcularSubtotal()))
            txtImpuesto.setText(String.format("%.2f", recibo.calcularImpuesto()))
            txtTotal.setText(String.format("%.2f", recibo.calcularTotal()))
        }

        btnLimpiar.setOnClickListener {
            txtNumRecibo.setText("")
            txtNombreRecibo.setText("")
            txtHorasNormal.setText("")
            txtHorasExtras.setText("")
            txtSubtotal.setText("")
            txtImpuesto.setText("")
            txtTotal.setText("")
            rdbAuxiliar.isChecked = true
        }

        btnRegresar.setOnClickListener {
            finish()
        }
    }
}