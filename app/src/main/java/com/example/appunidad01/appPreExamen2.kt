package com.example.appunidad01

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.appcompat.app.AlertDialog

class appPreExamen2 : AppCompatActivity() {
    private lateinit var txtNombre: EditText
    private lateinit var btnEntrar: Button
    private lateinit var btnSalir: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_app_pre_examen2)
        iniciarComponentes()
        eventosClick()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    fun iniciarComponentes(){
        txtNombre = findViewById<EditText>(R.id.txtNombre)
        btnEntrar = findViewById<Button>(R.id.btnEntrar)
        btnSalir = findViewById<Button>(R.id.btnSalir)
    }

    fun eventosClick(){
        btnEntrar.setOnClickListener {
            if(txtNombre.text.toString().contentEquals("")){
                Toast.makeText(this, R.string.strMensajeNomina, Toast.LENGTH_SHORT).show()
                txtNombre.requestFocus()
                return@setOnClickListener
            }
            val intent = Intent(this, ReciboNominaActivity::class.java)
            intent.putExtra("nombre", txtNombre.text.toString())
            startActivity(intent)
        }

        btnSalir.setOnClickListener {
            val builder = AlertDialog.Builder(this)
            builder.setTitle("Calculo de Pago de Nomina")
            builder.setMessage("¿Deseas salir de la aplicación?")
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