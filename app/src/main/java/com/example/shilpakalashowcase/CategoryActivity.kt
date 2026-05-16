package com.example.shilpakalashowcase

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.database.*

class CategoryActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: SculptureAdapter
    private lateinit var database: DatabaseReference

    private val list = mutableListOf<Sculpture>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_category)

        val categoryName = intent.getStringExtra("category") ?: ""

        // 🔥 MAKE SURE ID MATCHES XML
        recyclerView = findViewById(R.id.recyclerView)

        recyclerView.layoutManager = GridLayoutManager(this, 2)

        adapter = SculptureAdapter(list, this)
        recyclerView.adapter = adapter

        database = FirebaseDatabase.getInstance().getReference("sculptures")

        database.addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {

                list.clear()

                for (data in snapshot.children) {
                    val item = data.getValue(Sculpture::class.java)
                    if (item != null && item.category == categoryName) {
                        list.add(item)
                    }
                }

                adapter.notifyDataSetChanged()
            }

            override fun onCancelled(error: DatabaseError) {}
        })
    }
}