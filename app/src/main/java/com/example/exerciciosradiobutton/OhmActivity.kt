package com.example.exerciciosradiobutton

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class OhmActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ohm)

        val btnVoltar = findViewById<Button>(R.id.btnVoltar)
        val radioGroupOhm = findViewById<RadioGroup>(R.id.radioGroupOhm)
        val editTensao = findViewById<EditText>(R.id.editTensao)
        val editCorrente = findViewById<EditText>(R.id.editCorrente)
        val editResistencia = findViewById<EditText>(R.id.editResistencia)
        val btnCalcular = findViewById<Button>(R.id.btnCalcular)
        val textResultado = findViewById<TextView>(R.id.textResultado)

        btnVoltar.setOnClickListener {
            startActivity(Intent(this, MenuActivity::class.java))
            finish()
        }

        btnCalcular.setOnClickListener {
            val radioSelecionado = radioGroupOhm.checkedRadioButtonId

            if (radioSelecionado == -1) {
                Toast.makeText(this, "Selecione uma opção", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            try {
                when (radioSelecionado) {
                    R.id.radioTensao -> {
                        val correnteStr = editCorrente.text.toString()
                        val resistenciaStr = editResistencia.text.toString()

                        if (correnteStr.isEmpty() || resistenciaStr.isEmpty()) {
                            Toast.makeText(this, "Digite corrente e resistência", Toast.LENGTH_SHORT).show()
                            return@setOnClickListener
                        }

                        val corrente = correnteStr.toDouble()
                        val resistencia = resistenciaStr.toDouble()
                        val tensao = resistencia * corrente
                        textResultado.text = getString(R.string.voltagem_format, tensao)
                    }

                    R.id.radioCorrente -> {
                        val tensaoStr = editTensao.text.toString()
                        val resistenciaStr = editResistencia.text.toString()

                        if (tensaoStr.isEmpty() || resistenciaStr.isEmpty()) {
                            Toast.makeText(this, "Digite tensão e resistência", Toast.LENGTH_SHORT).show()
                            return@setOnClickListener
                        }

                        val tensao = tensaoStr.toDouble()
                        val resistencia = resistenciaStr.toDouble()

                        if (resistencia == 0.0) {
                            Toast.makeText(this, "Resistência não pode ser zero", Toast.LENGTH_SHORT).show()
                            return@setOnClickListener
                        }

                        val corrente = tensao / resistencia
                        textResultado.text = getString(R.string.corrente_format, corrente)
                    }

                    R.id.radioResistencia -> {
                        val tensaoStr = editTensao.text.toString()
                        val correnteStr = editCorrente.text.toString()

                        if (tensaoStr.isEmpty() || correnteStr.isEmpty()) {
                            Toast.makeText(this, "Digite tensão e corrente", Toast.LENGTH_SHORT).show()
                            return@setOnClickListener
                        }

                        val tensao = tensaoStr.toDouble()
                        val corrente = correnteStr.toDouble()

                        if (corrente == 0.0) {
                            Toast.makeText(this, "Corrente não pode ser zero", Toast.LENGTH_SHORT).show()
                            return@setOnClickListener
                        }

                        val resistencia = tensao / corrente
                        textResultado.text = getString(R.string.resistencia_format, resistencia)
                    }
                }
            } catch (e: Exception) {
                Toast.makeText(this, "Valor inválido", Toast.LENGTH_SHORT).show()
            }
        }
    }
}