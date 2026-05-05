package com.example.raktavahini

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.raktavahini.model.Donor
import com.google.firebase.database.FirebaseDatabase

class SearchActivity : AppCompatActivity() {

    private lateinit var list: ArrayList<Donor>
    private lateinit var adapter: DonorAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_search)

        list = ArrayList()
        adapter = DonorAdapter(this, list)

        val recycler = findViewById<RecyclerView>(R.id.recycler)
        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = adapter

        findViewById<Button>(R.id.btnSearch).setOnClickListener {
            val blood = findViewById<EditText>(R.id.etBlood).text.toString().trim().uppercase()
            if (blood.isEmpty()) {
                Toast.makeText(this, "Enter a blood group", Toast.LENGTH_SHORT).show()
            } else {
                fetchDonors(blood)
            }
        }

        // If called from AIActivity, auto-search
        intent.getStringExtra("blood")?.let { blood ->
            findViewById<EditText>(R.id.etBlood).setText(blood)
            fetchDonors(blood)
        }
    }

    private fun fetchDonors(blood: String) {
        val ref = FirebaseDatabase.getInstance("https://raktavahini-ccb86-default-rtdb.asia-southeast1.firebasedatabase.app").getReference("Donors")
        val tvCount = findViewById<TextView>(R.id.tvCount)

        tvCount.text = "Searching..."

        ref.get().addOnSuccessListener { snapshot ->
            list.clear()

            for (d in snapshot.children) {
                val donor = d.getValue(Donor::class.java)

                if (donor != null && donor.bloodGroup == blood) {
                    // Calculate eligibility: Eligible if never donated (0) OR last donation was > 90 days ago
                    val isEligible = if (donor.lastDonationDate == 0L) {
                        true
                    } else {
                        val daysSinceDonation = (System.currentTimeMillis() - donor.lastDonationDate) / (1000 * 60 * 60 * 24)
                        daysSinceDonation > 90
                    }

                    if (isEligible) {
                        list.add(donor)
                    }
                }
            }

            adapter.notifyDataSetChanged()
            tvCount.text = "${list.size} eligible donor(s) found for $blood"

        }.addOnFailureListener {
            Toast.makeText(this, "Error: ${it.message}", Toast.LENGTH_SHORT).show()
        }
    }
}