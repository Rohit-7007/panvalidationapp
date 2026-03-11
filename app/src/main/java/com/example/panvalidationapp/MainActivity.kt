package com.example.panvalidationapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val panField = findViewById<EditText>(R.id.editPAN)
        val pincodeField = findViewById<EditText>(R.id.editPincode)
        val validateButton = findViewById<Button>(R.id.btnValidate)

        validateButton.setOnClickListener {

            val pan = panField.text.toString()
            val pincode = pincodeField.text.toString()


            if (pan.isEmpty() || pincode.isEmpty()) {
                Toast.makeText(this, "Fields cannot be empty", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }


            val panPattern = Regex("^[A-Za-z0-9]{10}$")
            if (!panPattern.matches(pan)) {
                Toast.makeText(this, "PAN must be 10 alphanumeric characters", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }


            val pinPattern = Regex("^\\d{6}$")
            if (!pinPattern.matches(pincode)) {
                Toast.makeText(this, "Pincode must be a 6-digit number", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            Toast.makeText(this, "Validation Successful", Toast.LENGTH_SHORT).show()
        }
    }
}