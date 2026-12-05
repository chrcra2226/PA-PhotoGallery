package com.example.christophercrayton_photogallery

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.GridView
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

//Christopher Crayton
//PA Personal Photo Gallery App
//December 5, 2026
class MainActivity : AppCompatActivity() {
    lateinit var imgGrid: GridView
    lateinit var imagesList: List<GridViewModal>



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        imgGrid = findViewById(R.id.imagesGrid)
        //get the large image view
        val imgLarge = findViewById<ImageView>(R.id.imgLarge)

        //Add the images and titles to the list
        imagesList = ArrayList<GridViewModal>()
        imagesList = imagesList + GridViewModal(
            getString(R.string.txt_wonder1), R.drawable.img_wonder1)
        imagesList = imagesList + GridViewModal(
            getString(R.string.txt_wonder2), R.drawable.img_wonder2)
        imagesList = imagesList + GridViewModal(
            getString(R.string.txt_wonder3), R.drawable.img_wonder3)
        imagesList = imagesList + GridViewModal(
            getString(R.string.txt_wonder4), R.drawable.img_wonder4)
        imagesList = imagesList + GridViewModal(
            getString(R.string.txt_wonder5), R.drawable.img_wonder5)
        imagesList = imagesList + GridViewModal(
            getString(R.string.txt_wonder6), R.drawable.img_wonder6)
        val imgAdapter =
            ImageAdapter(this@MainActivity, imagesList)
        imgGrid.adapter = imgAdapter

        //when an image in the grid is tapped, show it larger
        imgGrid.onItemClickListener =
            AdapterView.OnItemClickListener { _, _, position, _ ->
                imgLarge.setImageResource(imagesList[position].imageId)
                imgLarge.visibility = View.VISIBLE
                Toast.makeText(
                    applicationContext,
                    "You Clicked " + imagesList[+position].imageName,
                    Toast.LENGTH_LONG).show()
            }
        //tapping the large image hides it again
        imgLarge.setOnClickListener {
            imgLarge.visibility = View.GONE
        }
    }
}