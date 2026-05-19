package com.example.appunidad01

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private lateinit var txtSalida: TextView
    private lateinit var txtNombre: EditText
    private lateinit var btnCLick: Button
    private lateinit var btnLimpiar: Button
    private lateinit var btnCerrar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        iniciarComponentes()
        eventosClick()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    fun iniciarComponentes() {
        txtSalida = findViewById(R.id.txtSalida)
        txtNombre = findViewById(R.id.txtNombre)
        btnCLick = findViewById(R.id.btnClick)
        btnLimpiar = findViewById(R.id.btnLimpiar)
        btnCerrar = findViewById(R.id.btnCerrar)
    }

    fun eventosClick() {
        btnCLick.setOnClickListener {
            var strMensaje = ""
            if (txtNombre.text.toString().contentEquals("")) {
                Toast.makeText(applicationContext, "Falto capturar el nombre", Toast.LENGTH_SHORT).show()
            } else {
                strMensaje = "Hola " + txtNombre.text.toString() + " ¿Como estas?"
                txtSalida.text = strMensaje
            }
        }

        btnLimpiar.setOnClickListener {
            txtSalida.text = ""
            txtNombre.setText("")
        }

        btnCerrar.setOnClickListener {
            val builder = AlertDialog.Builder(this)
            builder.setTitle("App Hola")
            builder.setMessage("¿Deseas Salir de la app?")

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