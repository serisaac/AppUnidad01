package com.example.appunidad01

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class appGrados : AppCompatActivity() {
    private lateinit var txtCantidad: EditText
    private lateinit var rdbCel: RadioButton
    private lateinit var rdbFah: RadioButton
    private lateinit var txtRes: TextView
    private lateinit var btnCalcular: Button
    private lateinit var btnLimpiar: Button
    private lateinit var btnSalir: Button


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_app_grados)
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
        rdbCel = findViewById<RadioButton>(R.id.rdbCel)
        rdbFah = findViewById<RadioButton>(R.id.rdbFah)
        txtRes = findViewById<TextView>(R.id.txtResultado)
        btnCalcular = findViewById<Button>(R.id.btnCalcular)
        btnLimpiar = findViewById<Button>(R.id.btnLimpiar)
        btnSalir = findViewById<Button>(R.id.btnCerrar)
    }
    fun eventosClick(){
        btnCalcular.setOnClickListener {
            //Validar
            if(txtCantidad.text.toString().contentEquals("")){
                Toast.makeText(this, R.string.strMensaje,
                    Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            var cantidad: Float = txtCantidad.text.toString().toFloat()
            if(rdbCel.isChecked){
                var cel: Float = 0.0f
                cel = (cantidad * 9/5) + 32
                txtRes.text = cel.toString()
            }
            else{
                var fah: Float = 0.0f
                fah = (cantidad -32) * 5/9
                txtRes.text = fah.toString()
            }
        }
        btnLimpiar.setOnClickListener {
            txtRes.text = ""
            txtCantidad.setText("")
        }
        btnSalir.setOnClickListener {
            val builder = AlertDialog.Builder(this)
            builder.setTitle("App Grados")
            builder.setMessage("¿Deseas salir de la aplicacion app grados?")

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