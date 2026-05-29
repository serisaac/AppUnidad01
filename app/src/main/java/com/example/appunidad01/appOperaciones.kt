package com.example.appunidad01

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class appOperaciones : AppCompatActivity() {
    private lateinit var txtNum1: EditText
    private lateinit var txtNum2: EditText
    private lateinit var spnOperaciones: Spinner
    private lateinit var imgOperacion: ImageView
    private lateinit var txtResultadoOp: TextView
    private lateinit var btnCalcular: Button
    private lateinit var btnLimpiar: Button
    private lateinit var btnCerrar: Button
    private var pos: Int = 0
    private var primeraVez: Boolean = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_app_operaciones)
        iniciarComponentes()
        eventosClick()

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    fun iniciarComponentes(){
        txtNum1 = findViewById<EditText>(R.id.txtNum1)
        txtNum2 = findViewById<EditText>(R.id.txtNum2)
        spnOperaciones = findViewById<Spinner>(R.id.spnOperaciones)
        imgOperacion = findViewById<ImageView>(R.id.imgOperacion)
        txtResultadoOp = findViewById<TextView>(R.id.txtResultadoOp)
        btnCalcular = findViewById<Button>(R.id.btnCalcular)
        btnLimpiar = findViewById<Button>(R.id.btnLimpiar)
        btnCerrar = findViewById<Button>(R.id.btnCerrar)

        val items = resources.getStringArray(R.array.strOperaciones)
        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, items)
        spnOperaciones.adapter = adapter
    }

    fun eventosClick(){
        spnOperaciones.onItemSelectedListener = object : AdapterView.OnItemSelectedListener{
            override fun onItemSelected(p0: AdapterView<*>?, p1: View?, p2: Int, p3: Long) {
                pos = p2
                when(p2){
                    0 -> imgOperacion.setImageResource(R.mipmap.operaciones)
                    1 -> imgOperacion.setImageResource(R.mipmap.suma)
                    2 -> imgOperacion.setImageResource(R.mipmap.resta)
                    3 -> imgOperacion.setImageResource(R.mipmap.multiplicar)
                    4 -> imgOperacion.setImageResource(R.mipmap.dividir)
                }
            }
            override fun onNothingSelected(p0: AdapterView<*>?) {
            }
        }

        btnCalcular.setOnClickListener {
            if(txtNum1.text.toString().contentEquals("") || txtNum2.text.toString().contentEquals("")){
                Toast.makeText(this, R.string.strMensajeOP, Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val num1: Float = txtNum1.text.toString().toFloat()
            val num2: Float = txtNum2.text.toString().toFloat()

            if(num1 == 0f || num2 == 0f){
                Toast.makeText(this, R.string.strMensajeOP, Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val resultado = when(pos){
                1 -> num1 + num2
                2 -> num1 - num2
                3 -> num1 * num2
                4 -> num1 / num2
                else -> 0.0f
            }
            txtResultadoOp.setText("Resultado: ${"%.2f".format(resultado)}")
        }

        btnLimpiar.setOnClickListener {
            primeraVez = true
            spnOperaciones.setSelection(0)
            txtNum1.setText("")
            txtNum2.setText("")
            txtResultadoOp.setText(R.string.strResultado)
            imgOperacion.setImageResource(R.mipmap.operaciones)
        }

        btnCerrar.setOnClickListener {
            val builder = AlertDialog.Builder(this)
            builder.setTitle("App Operaciones")
            builder.setMessage("¿Deseas salir de la app?")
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