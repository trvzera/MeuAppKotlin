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
            val digitado = editText.text.toString().trim()

            if (digitado.isEmpty()) {
                Toast.makeText(this, "Por favor, digite algo!", Toast.LENGTH_SHORT)
                    .show()
            } else {
                txtView.text = "Digitado: $digitado!"

                Toast.makeText(
                    this,
                    "$digitado",
                    Toast.LENGTH_LONG
                ).show()

                editText.text.clear()
            }
        }
    }
}