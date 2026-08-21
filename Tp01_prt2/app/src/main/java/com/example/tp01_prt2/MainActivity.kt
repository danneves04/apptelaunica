package com.example.tp01_prt2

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
        val edtTemperatura = findViewById<EditText>(R.id.edtTextTemperatura)
        val btnTranformar = findViewById<Button>(R.id.btnTransformar)
        val txtTemperatura = findViewById<TextView>(R.id.txtFhareinheit)

        btnTranformar.setOnClickListener {
            val TempC = edtTemperatura.text.toString().toDouble()
            val TempF = (TempC * 1.8) + 32
            txtTemperatura.setText("A temperatura em Fº:$TempF")

            edtTemperatura.text.clear()
        }
    }
}