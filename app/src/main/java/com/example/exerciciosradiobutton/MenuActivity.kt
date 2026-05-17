package com.example.exerciciosradiobutton

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MenuActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)

        val btnGeometria = findViewById<Button>(R.id.btnGeometria)
        val btnOhm = findViewById<Button>(R.id.btnOhm)

        btnGeometria.setOnClickListener {
            startActivity(Intent(this, GeometriaActivity::class.java))
        }

        btnOhm.setOnClickListener {
            startActivity(Intent(this, OhmActivity::class.java))
        }
    }
}