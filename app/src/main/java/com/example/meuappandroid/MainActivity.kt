package com.example.meuappandroid

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val txtView = findViewById<TextView>(R.id.txtView)
        val editText = findViewById<EditText>(R.id.txtEdit)
        val btn = findViewById<Button>(R.id.btn)

        btn.setOnClickListener {
            val destino = editText.text.toString().trim()

            if (destino.isEmpty()) {
                Toast.makeText(this, "Por favor, digite um destino algo!", Toast.LENGTH_SHORT)
                    .show()
            } else {
                txtView.text = "Rumo: $destino! 🚀"

                Toast.makeText(
                    this,
                    "Calculando rota para: $destino! 🚀",
                    Toast.LENGTH_LONG
                ).show()

                editText.text.clear()
            }
        }
    }
}