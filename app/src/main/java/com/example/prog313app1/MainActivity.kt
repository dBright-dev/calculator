package com.example.prog313app1

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    lateinit var btnAdd : Button
    lateinit var btnSub : Button
    lateinit var btnTimes : Button
    lateinit var btnDivide : Button

    lateinit var  etNum1 : EditText
    lateinit var  etNum2 : EditText
    lateinit var  results : TextView
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
//            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
//            insets
//        }

        btnAdd = findViewById<Button>(R.id.btn_add)
        btnSub = findViewById<Button>(R.id.btn_subtract)
        btnTimes = findViewById<Button>(R.id.btn_multiple)
        btnDivide = findViewById<Button>(R.id.btn_divide)

        etNum1 = findViewById<EditText>(R.id.et_num1) 
        etNum2 = findViewById<EditText>(R.id.et_num2)
        results = findViewById(R.id.tv_Answer)

        // Set OnClick Listeners
        btnAdd.setOnClickListener {
            calculate('+')
        }
        btnSub.setOnClickListener {
            calculate('-')
        }
        btnTimes.setOnClickListener {
            calculate('*')
        }
        btnDivide.setOnClickListener {
            calculate('/')
        }
    }

    private fun calculate(operator : Char) {
        val stringnum1 = etNum1.text.toString()
        val stringnum2 = etNum2.text.toString()

        //validate
        if (stringnum1.isEmpty() || stringnum2.isEmpty())
        {
            Toast.makeText(this, "Please enter both numbers", Toast.LENGTH_SHORT).show()
            return
        }

        val num1 = stringnum1.toDouble()
        val num2 = stringnum2.toDouble()
        var answer = 0.0

        when (operator)
        {
            '+' -> answer = num1 + num2
            '-' -> answer = num1 - num2
            '*' -> answer = num1 * num2
            '/' -> {
                if (num2 != 0.0) {
                    answer = num1 / num2
                } else {
                    results.text = "Error cannot be divided by Zero (0)"
                    return
                }
            }
        }

        //Display the answer
        results.text = "Result: $answer"

    }
}