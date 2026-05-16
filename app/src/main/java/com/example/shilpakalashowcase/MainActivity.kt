package com.example.shilpakalashowcase

import android.content.Intent
import android.os.Bundle
import android.widget.SearchView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.firebase.database.*

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: SculptureAdapter
    private lateinit var database: DatabaseReference

    // ✅ Visible list
    private val list = mutableListOf<Sculpture>()

    // ✅ Original full list
    private val originalList = mutableListOf<Sculpture>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // ✅ RecyclerView
        recyclerView = findViewById(R.id.recyclerView)

        recyclerView.layoutManager = GridLayoutManager(this, 2)

        adapter = SculptureAdapter(list, this)

        recyclerView.adapter = adapter

        android.widget.Toast.makeText(
            this,
            "Loading sculptures...",
            android.widget.Toast.LENGTH_SHORT
        ).show()

        // ✅ Firebase
        database = FirebaseDatabase.getInstance().getReference("sculptures")

        database.addValueEventListener(object : ValueEventListener {

            override fun onDataChange(snapshot: DataSnapshot) {

                list.clear()
                originalList.clear()

                for (data in snapshot.children) {

                    val item = data.getValue(Sculpture::class.java)

                    if (item != null) {

                        list.add(item)
                        originalList.add(item)
                    }
                }

                adapter.notifyDataSetChanged()
            }

            override fun onCancelled(error: DatabaseError) {

            }
        })

        // ✅ SEARCH
        val searchView = findViewById<SearchView>(R.id.searchView)

        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {

            override fun onQueryTextSubmit(query: String?): Boolean {
                return false
            }

            override fun onQueryTextChange(newText: String?): Boolean {

                list.clear()

                if (newText.isNullOrEmpty()) {

                    list.addAll(originalList)

                } else {

                    val searchText = newText.trim().lowercase()

                    for (item in originalList) {

                        val title =
                            item.title?.trim()?.lowercase()

                        if (title?.contains(searchText) == true) {

                            list.add(item)
                        }
                    }
                }

                adapter.notifyDataSetChanged()

                return true
            }
        })

        // ✅ CATEGORY FILTERS
        findViewById<TextView>(R.id.catAll).setOnClickListener {
            filterCategory("All")
        }

        findViewById<TextView>(R.id.catReligious).setOnClickListener {
            filterCategory("Religious")
        }

        findViewById<TextView>(R.id.catTempleArch).setOnClickListener {
            filterCategory("Temple")
        }

        findViewById<TextView>(R.id.catSpiritual).setOnClickListener {
            filterCategory("Spiritual")
        }

        findViewById<TextView>(R.id.catHomeDecor).setOnClickListener {
            filterCategory("Home")
        }

        findViewById<TextView>(R.id.catAnimal).setOnClickListener {
            filterCategory("Animal")
        }

        findViewById<TextView>(R.id.catCustom).setOnClickListener {
            filterCategory("Custom")
        }

        // ✅ Bottom Navigation
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNav)

        bottomNav.setOnItemSelectedListener { item ->

            when (item.itemId) {

                R.id.nav_home -> true

                R.id.nav_favorites -> {

                    startActivity(
                        Intent(this, FavoritesActivity::class.java)
                    )

                    true
                }

                R.id.nav_enquiry -> {

                    startActivity(
                        Intent(this, EnquiryActivity::class.java)
                    )

                    true
                }

                else -> false
            }
        }
    }

    // ✅ Category Filter Function
    private fun filterCategory(category: String) {

        list.clear()

        if (category.equals("All", true)) {

            list.addAll(originalList)

        } else {

            for (item in originalList) {

                val itemCategory =
                    item.category?.trim()?.lowercase()

                val selectedCategory =
                    category.trim().lowercase()

                if (itemCategory == selectedCategory) {

                    list.add(item)
                }
            }
        }

        adapter.notifyDataSetChanged()

        // ✅ SAFE empty check
        if (list.isEmpty()) {

            android.widget.Toast.makeText(
                this,
                "No sculptures found",
                android.widget.Toast.LENGTH_SHORT
            ).show()
        }
    }
}