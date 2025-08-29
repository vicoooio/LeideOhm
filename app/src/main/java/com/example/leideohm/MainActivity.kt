package com.example.leideohm

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity(R.layout.activity_main) {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
            val edtTensao = findViewById<EditText>(R.id.edt_tensao)
            val edtCorrente = findViewById<EditText>(R.id.edt_corrente)
            val edtResist = findViewById<EditText>(R.id.edt_resist)
            val btnCalcular = findViewById<Button>(R.id.btn_calc)

        btnCalcular.setOnClickListener {
            val tensaoStr = edtTensao.text.toString()
            val correnteStr = edtCorrente.text.toString()
            val resistStr = edtResist.text.toString()

            when {
                tensaoStr != null && correnteStr != null -> {
                    val tensao = tensaoStr.toDouble()
                    val corrente = correnteStr.toDouble()
                    val resistencia = tensao / corrente
                    showResult("A Resistência é: $resistencia Ω")
                }
                tensaoStr != null && resistStr != null -> {
                    val tensao = tensaoStr.toDouble()
                    val resistencia = resistStr.toDouble()
                    if (resistencia != 0.0) {
                        val corrente = tensao / resistencia
                        showResult("A Corrente é: $corrente A")
                    } else {
                        showResult("Erro: Resistência não pode ser zero.")
                    }
                }
                correnteStr != null && resistStr != null -> {
                    val corrente = correnteStr.toDouble()
                    val resistencia = resistStr.toDouble()
                    val tensao = corrente * resistencia
                    showResult("A Tensão é: $tensao V")
                }
                else -> {
                    Toast.makeText(this, "Por favor, preencha dois dos campos!", Toast.LENGTH_SHORT).show()
                }
            }
            edtTensao.text?.clear()
            edtCorrente.text?.clear()
            edtResist.text?.clear()
        }
    }
    private fun showResult(message: String) {
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Resultado")
        builder.setMessage(message)
        builder.create().show()
    }
}
