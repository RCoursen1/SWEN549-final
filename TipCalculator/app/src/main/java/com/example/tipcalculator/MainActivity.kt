package com.example.tipcalculator

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var etBill: EditText
    private lateinit var etTipPercent: EditText
    private lateinit var tvTipAmount: TextView
    private lateinit var tvTotal: TextView
    private lateinit var btnCalculate: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etBill        = findViewById(R.id.etBill)
        etTipPercent  = findViewById(R.id.etTipPercent)
        tvTipAmount   = findViewById(R.id.tvTipAmount)
        tvTotal       = findViewById(R.id.tvTotal)
        btnCalculate  = findViewById(R.id.btnCalculate)

        btnCalculate.setOnClickListener {
            calculateTip()
        }
    }

    private fun calculateTip() {
        val billText = etBill.text.toString().trim()
        val tipText  = etTipPercent.text.toString().trim()

        if (billText.isEmpty()) {
            Toast.makeText(this, "Please enter a bill amount", Toast.LENGTH_SHORT).show()
            return
        }
        if (tipText.isEmpty()) {
            Toast.makeText(this, "Please enter a tip percentage", Toast.LENGTH_SHORT).show()
            return
        }

        val billAmount  = billText.toDoubleOrNull()
        val tipPercent  = tipText.toDoubleOrNull()

        if (billAmount == null || billAmount < 0) {
            Toast.makeText(this, "Please enter a valid bill amount", Toast.LENGTH_SHORT).show()
            return
        }
        if (tipPercent == null || tipPercent < 0) {
            Toast.makeText(this, "Please enter a valid tip percentage", Toast.LENGTH_SHORT).show()
            return
        }

        val tipAmount = billAmount * (tipPercent / 100.0)
        val total     = billAmount + tipAmount

        tvTipAmount.text = "$%.2f".format(tipAmount)
        tvTotal.text     = "$%.2f".format(total)
    }
}
