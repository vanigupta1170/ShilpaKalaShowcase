package com.example.shilpakalashowcase

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class EnquiryActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_enquiry)

        // ✅ Correct ID used here
        val recycler = findViewById<RecyclerView>(R.id.enquiryRecyclerView)

        recycler.layoutManager = LinearLayoutManager(this)

        val list = EnquiryManager.getEnquiry(this)

        recycler.adapter = EnquiryAdapter(list)
    }
}