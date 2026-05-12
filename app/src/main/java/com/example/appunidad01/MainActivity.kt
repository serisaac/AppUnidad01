package com.example.appunidad01

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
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
    fun iniciarComponentes(){
        //Relazionar los objetos del layout con los objetos de kolitilin
        txtSalida = findViewById<TextView>(R.id.txtSalida)
        txtNombre = findViewById<EditText>(R.id.txtNombre)
        btnCLick = findViewById<Button>(R.id.btnVlic)
        btnLimpiar = findViewById<Button>(R.id.btnLimpiar)
        btnCerrar = findViewById<Button>(R.id.btnCerrar)
    }

    fun eventosClick(){
        btnCLick.setOnClickListener {
            //Declarar una variable
            var strMensaje: String = ""
            //Validar
            if(txtNombre.text.toString().contentEquals(charSequence = "")){
                Toast.makeText(applicationContext, "Falto capturar el nombre", Toast.LENGTH_SHORT).show()
            } else {
                strMensaje = "Hola " + txtNombre.text.toString() + " Como estas?"
                txtSalida.text = strMensaje.toString();
            }
        }
        btnLimpiar.setOnClickListener {
            txtSalida.text = ""
            txtNombre.setText("")
        }
        btnCerrar.setOnClickListener {
            finish()
        }
    }
}