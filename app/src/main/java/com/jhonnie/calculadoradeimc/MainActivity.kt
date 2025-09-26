package com.jhonnie.calculadoradeimc

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val entradaPeso = findViewById<EditText>(R.id.etEntradaPeso)
        val entradaAltura = findViewById<EditText>(R.id.etEntradaAltura)
        val btCalc = findViewById<Button>(R.id.btCalcular)
        btCalc.setOnClickListener {
            val peso = entradaPeso.text.toString().toFloat()
            val altura = entradaAltura.text.toString().toFloat()
            val resultado = (Math.round((peso/(altura*altura))*100)/100.0f)
            val saida = findViewById<TextView>(R.id.tvResultado)
            saida.setText("Resultado: $resultado")
            entradaPeso.text.clear()
            entradaAltura.text.clear()
        }
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}