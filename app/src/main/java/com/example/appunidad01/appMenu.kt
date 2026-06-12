package com.example.appunidad01

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class AppMenu : AppCompatActivity() {
    private lateinit var crvHola : CardView
    private lateinit var crvImc : CardView
    private lateinit var crvGrados : CardView
    private lateinit var crvMonedas : CardView
    private lateinit var crvCotizacion : CardView
    private lateinit var crvSpinner : CardView
    private lateinit var crvSalir: CardView
    private lateinit var crvPre1: CardView
    private lateinit var crvPre2: CardView


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_app_menu)
        iniciarComponentes()
        eventosClick()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    fun iniciarComponentes(){
        crvHola = findViewById(R.id.crvHola)
        crvImc = findViewById(R.id.crvIMC)
        crvGrados = findViewById(R.id.crvConversion)
        crvMonedas = findViewById(R.id.crvMoneda)
        crvCotizacion = findViewById(R.id.crvCotizacion)
        crvSpinner = findViewById(R.id.crvSpinner)
        crvSalir = findViewById(R.id.crvSalir)
        crvPre1 = findViewById(R.id.crvPre1)
        crvPre2 = findViewById(R.id.crvPre2)

    }

    fun eventosClick(){
        crvHola.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }
        crvImc.setOnClickListener {
            val intent = Intent(this, appImc::class.java)
            startActivity(intent)
        }
        crvGrados.setOnClickListener {
            val intent = Intent( this, appGrados::class.java)
            startActivity(intent)
        }
        crvMonedas.setOnClickListener {
            val intent = Intent(this, appMonedas::class.java)
            startActivity(intent)
        }
        crvPre1.setOnClickListener {
            val intent = Intent(this, appOperaciones::class.java)
            startActivity(intent)
        }
        crvCotizacion.setOnClickListener {
            val intent = Intent(this, appCliente::class.java)
            startActivity(intent)
        }
        crvPre2.setOnClickListener {
            val intent = Intent(this, appPreExamen2:: class.java)
            startActivity(intent)
        }

        
        crvSalir.setOnClickListener {
            val builder = AlertDialog.Builder(this)
            builder.setTitle("App Menu")
            builder.setMessage("¿Desea salir de la aplicación?")
            builder.setPositiveButton("Si") { dialog, which ->
                finish()
        }
            builder.setNegativeButton("No") { dialog, which ->
                dialog.dismiss()
            }
            val dialog = builder.create()
            builder.show()
        }

        

    }
}
