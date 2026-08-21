package com.example.tp01_prt1

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        val NomeUser = findViewById<EditText>(R.id.edtTextNomeUser)
        val IdadeUser = findViewById<EditText>(R.id.edtTextIdadeUser)
        val txtSaudacao = findViewById<TextView>(R.id.txtSaudacao)
        val btnSaudar = findViewById<Button>(R.id.btnSaudar)

        btnSaudar.setOnClickListener {
            txtSaudacao.setText("Ola ${NomeUser.text}, agradecemos a por suas informarçôes de Idade: ${IdadeUser.text}")
        }
    }
}

