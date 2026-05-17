package com.example.exerciciosradiobutton

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.math.PI

class GeometriaActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_geometria)

        val btnVoltar = findViewById<Button>(R.id.btnVoltar)
        val radioGroupForma = findViewById<RadioGroup>(R.id.radioGroupForma)
        val editRaio = findViewById<EditText>(R.id.editRaio)
        val editBase = findViewById<EditText>(R.id.editBase)
        val editAltura = findViewById<EditText>(R.id.editAltura)
        val btnCalcular = findViewById<Button>(R.id.btnCalcular)
        val textResultado = findViewById<TextView>(R.id.textResultado)

        btnVoltar.setOnClickListener {
            startActivity(Intent(this, MenuActivity::class.java))
            finish()
        }

        btnCalcular.setOnClickListener {
            val radioSelecionado = radioGroupForma.checkedRadioButtonId

            if (radioSelecionado == -1) {
                Toast.makeText(this, "Selecione uma opção", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            try {
                when (radioSelecionado) {
                    R.id.radioCirculo -> {
                        val raioStr = editRaio.text.toString()

                        if (raioStr.isEmpty()) {
                            Toast.makeText(this, "Digite o raio", Toast.LENGTH_SHORT).show()
                            return@setOnClickListener
                        }

                        val raio = raioStr.toDouble()
                        val area = PI * raio * raio
                        textResultado.text = getString(R.string.area_format, area)
                    }

                    R.id.radioRetangulo -> {
                        val baseStr = editBase.text.toString()
                        val alturaStr = editAltura.text.toString()

                        if (baseStr.isEmpty() || alturaStr.isEmpty()) {
                            Toast.makeText(this, "Digite base e altura", Toast.LENGTH_SHORT).show()
                            return@setOnClickListener
                        }

                        val base = baseStr.toDouble()
                        val altura = alturaStr.toDouble()
                        val area = base * altura
                        textResultado.text = getString(R.string.area_format, area)
                    }

                    R.id.radioTriangulo -> {
                        val baseStr = editBase.text.toString()
                        val alturaStr = editAltura.text.toString()

                        if (baseStr.isEmpty() || alturaStr.isEmpty()) {
                            Toast.makeText(this, "Digite base e altura", Toast.LENGTH_SHORT).show()
                            return@setOnClickListener
                        }

                        val base = baseStr.toDouble()
                        val altura = alturaStr.toDouble()
                        val area = (base * altura) / 2
                        textResultado.text = getString(R.string.area_format, area)
                    }
                }
            } catch (e: Exception) {
                Toast.makeText(this, "Valor inválido", Toast.LENGTH_SHORT).show()
            }
        }
    }
}