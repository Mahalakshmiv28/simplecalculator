package com.example.simplecalculator   // Change if needed

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etNumber1 = findViewById<EditText>(R.id.etNumber1)
        val etNumber2 = findViewById<EditText>(R.id.etNumber2)
        val btnAdd = findViewById<Button>(R.id.btnAdd)
        val btnSub = findViewById<Button>(R.id.btnSub)
        val btnMul = findViewById<Button>(R.id.btnMul)
        val btnDiv = findViewById<Button>(R.id.btnDiv)
        val tvResult = findViewById<TextView>(R.id.tvResult)

        fun getNumbers(): Pair<Double, Double>? {
            val num1 = etNumber1.text.toString().trim()
            val num2 = etNumber2.text.toString().trim()

            if (num1.isEmpty() || num2.isEmpty()) {
                Toast.makeText(this, "Enter both numbers", Toast.LENGTH_SHORT).show()
                return null
            }

            return Pair(num1.toDouble(), num2.toDouble())
        }

        btnAdd.setOnClickListener {
            val numbers = getNumbers()
            numbers?.let {
                val result = it.first + it.second
                tvResult.text = "Result: $result"
            }
        }

        btnSub.setOnClickListener {
            val numbers = getNumbers()
            numbers?.let {
                val result = it.first - it.second
                tvResult.text = "Result: $result"
            }
        }

        btnMul.setOnClickListener {
            val numbers = getNumbers()
            numbers?.let {
                val result = it.first * it.second
                tvResult.text = "Result: $result"
            }
        }

        btnDiv.setOnClickListener {
            val numbers = getNumbers()
            numbers?.let {
                if (it.second == 0.0) {
                    Toast.makeText(this, "Cannot divide by zero", Toast.LENGTH_SHORT).show()
                } else {
                    val result = it.first / it.second
                    tvResult.text = "Result: $result"
                }
            }
        }
    }
}