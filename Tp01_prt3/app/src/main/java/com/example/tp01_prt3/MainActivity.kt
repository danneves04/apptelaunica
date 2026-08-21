package com.example.tp01_prt3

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
        setContentView(R.layout.activity_main)
        val edtTensao = findViewById<EditText>(R.id.edtTextTensao)
        val edtRessistencia = findViewById<EditText>(R.id.edtTextResistencia)
        val edtCorrente = findViewById<EditText>(R.id.edtTextCorrente)
        val btnCalcular = findViewById<Button>(R.id.btnCalcular)
        val txtResultado = findViewById<TextView>(R.id.txtResultado)

        btnCalcular.setOnClickListener {
            if(edtTensao.text.toString() == ""){
                val valorRessistencia = edtRessistencia.text.toString().toDouble()
                val valorCorrente = edtCorrente.text.toString().toDouble()
                val resultado = valorRessistencia * valorCorrente
                txtResultado.setText("O valor da Tensão é:$resultado")
                edtRessistencia.text.clear()
                edtCorrente.text.clear()

            }else if(edtRessistencia.text.toString() == ""){
                val valorTensao = edtTensao.text.toString().toDouble()
                val valorCorrente = edtCorrente.text.toString().toDouble()
                val resultado = valorTensao / valorCorrente
                txtResultado.setText("O valor da Ressistência é:$resultado")
                edtTensao.text.clear()
                edtCorrente.text.clear()

            }
            else{
                val valorTensao = edtTensao.text.toString().toDouble()
                val valorRessistencia = edtRessistencia.text.toString().toDouble()
                val resultado = valorTensao / valorRessistencia
                txtResultado.setText("O valor da Corrente é:$resultado")
                edtTensao.text.clear()
                edtRessistencia.text.clear()
            }
        }

    }
}