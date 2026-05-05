package com.example.raktavahini

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.raktavahini.model.Donor
import com.google.firebase.database.FirebaseDatabase

class RegisterActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val db = FirebaseDatabase.getInstance("https://raktavahini-ccb86-default-rtdb.asia-southeast1.firebasedatabase.app").getReference("Donors")

        findViewById<Button>(R.id.btnSubmit).setOnClickListener {

            val name     = findViewById<EditText>(R.id.etName).text.toString().trim()
            val blood    = findViewById<EditText>(R.id.etBlood).text.toString().trim().uppercase()
            val location = findViewById<EditText>(R.id.etLocation).text.toString().trim()
            val phone    = findViewById<EditText>(R.id.etPhone).text.toString().trim()

            if (name.isEmpty() || blood.isEmpty() || location.isEmpty() || phone.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val donor = Donor(name, blood, location, 0L, phone)
            val id = db.push().key!!

            db.child(id).setValue(donor)
                .addOnSuccessListener {
                    Toast.makeText(this, "Registered successfully! 🎉", Toast.LENGTH_SHORT).show()
                    finish()
                }
                .addOnFailureListener {
                    Toast.makeText(this, "Failed: ${it.message}", Toast.LENGTH_SHORT).show()
                }
        }
    }
}