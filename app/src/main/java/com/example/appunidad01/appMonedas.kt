package com.example.appunidad01

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class appMonedas : AppCompatActivity() {
    private lateinit var txtCantidad: EditText
    private lateinit var spnMonedas: Spinner
    private lateinit var txtxResutado: TextView
    private lateinit var btnConvertir: Button
    private lateinit var btnLimpiar: Button
    private lateinit var btnCerrar: Button
    private var pos: Int =0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_app_monedas)
        iniciarComponentes()
        eventosClick()

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
    fun iniciarComponentes(){
        txtCantidad = findViewById<EditText>(R.id.txtCantidad)
        spnMonedas = findViewById<Spinner>(R.id.spnMonedas)
        txtxResutado = findViewById<TextView>(R.id.txtResultado)

        btnConvertir = findViewById<Button>(R.id.btnConvertir)
        btnLimpiar = findViewById<Button>(R.id.btnLimpiar)
        btnCerrar = findViewById<Button>(R.id.btnCerrar)

        //Obtener los items del array-string ponerlo en el adapter
        val items = resources.getStringArray(R.array.strMonedas)
        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, items)
        spnMonedas.adapter = adapter
    }
    fun eventosClick(){
        spnMonedas.onItemSelectedListener = object : AdapterView.OnItemSelectedListener{
            override fun onItemSelected(p0: AdapterView<*>?, p1: View?, p2: Int, p3: Long) {
                pos = p2
            }

            override fun onNothingSelected(p0: AdapterView<*>?) {
                TODO("Not yet implemented")
            }
        }
        btnConvertir.setOnClickListener {
            if(txtCantidad.text.toString().contentEquals( "")){
                Toast.makeText(this,
                    R.string.strMensaje, Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val dolarA: Float = getString(R.string.strDolarA).toFloat()
            val dolarC: Float = getString(R.string.strDolarC).toFloat()
            val euro: Float = getString(R.string.strEuro).toFloat()
            val libra: Float = getString(R.string.strLibra).toFloat()
            val canMx: Float = txtCantidad.text.toString().toFloat()
            //spnMonedas.setSelection(0)
            val resultado = when(pos){
                0->canMx/dolarA
                1->canMx/dolarC
                2->canMx/euro
                3->canMx/libra
                else -> 0.0f
            }
            txtxResutado.setText(String.format("%.2f", resultado))
        }
        btnLimpiar.setOnClickListener {
            spnMonedas.setSelection(0)
            txtCantidad.setText("")
            txtxResutado.setText("")
        }
        btnCerrar.setOnClickListener {
            val builder = AlertDialog.Builder(this)
            builder.setTitle("App Convertidor de Monedas")
            builder.setMessage("¿Deseas Salir de la app Monedas?")

            builder.setPositiveButton("Aceptar") { dialog, which ->
                finish()
            }
            builder.setNegativeButton("Cancelar") { dialog, which ->
                Toast.makeText(this, "Continua en la app", Toast.LENGTH_SHORT).show()
            }
            builder.show()
        }
    }
}