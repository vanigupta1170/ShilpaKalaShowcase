package com.example.shilpakalashowcase

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val title = intent.getStringExtra("title")
        val desc = intent.getStringExtra("desc")
        val imageName = intent.getStringExtra("image")

        val titleView = findViewById<TextView>(R.id.detailTitle)
        val descView = findViewById<TextView>(R.id.detailDesc)
        val imageView = findViewById<ImageView>(R.id.detailImage)

        val likeBtn = findViewById<ImageView>(R.id.likeButton)
        val enquiryBtn = findViewById<Button>(R.id.btnEnquiry)

        val whatsappBtn = findViewById<Button>(R.id.whatsappButton)
        val shareBtn = findViewById<Button>(R.id.shareButton)

        titleView.text = title
        descView.text = desc

        val imageResId = resources.getIdentifier(imageName, "drawable", packageName)
        imageView.setImageResource(imageResId)

        val item = Sculpture(title, desc, imageName, "")

        // ❤️ FAVORITES
        var favList = FavoritesManager.getFavorites(this)
        var isFav = favList.any { it.title == title }

        likeBtn.setImageResource(
            if (isFav) R.drawable.ic_heart_filled else R.drawable.ic_heart_outline
        )

        likeBtn.setOnClickListener {
            if (isFav) {
                favList.removeAll { it.title == title }
                Toast.makeText(this, "Removed from Favorites", Toast.LENGTH_SHORT).show()
            } else {
                favList.add(item)
                Toast.makeText(this, "Added to Favorites", Toast.LENGTH_SHORT).show()
            }

            FavoritesManager.saveFavorites(this, favList)
            isFav = !isFav

            likeBtn.setImageResource(
                if (isFav) R.drawable.ic_heart_filled else R.drawable.ic_heart_outline
            )
        }

        // 🔶 ENQUIRY
        var enquiryList = EnquiryManager.getEnquiry(this)
        var isAdded = enquiryList.any { it.title == title }

        enquiryBtn.text = if (isAdded) "Added to Enquiry" else "Add to Enquiry"

        enquiryBtn.setOnClickListener {
            if (!isAdded) {
                enquiryList.add(item)
                EnquiryManager.saveEnquiry(this, enquiryList)

                enquiryBtn.text = "Added to Enquiry"
                Toast.makeText(this, "Added to Enquiry", Toast.LENGTH_SHORT).show()

                isAdded = true
            }
        }

        // WhatsApp
        whatsappBtn.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW)
            intent.data = android.net.Uri.parse("https://wa.me/919999999999")
            startActivity(intent)
        }

        // Share
        shareBtn.setOnClickListener {
            val intent = Intent(Intent.ACTION_SEND)
            intent.type = "text/plain"
            intent.putExtra(Intent.EXTRA_TEXT, "$title\n$desc")
            startActivity(Intent.createChooser(intent, "Share"))
        }
    }
}