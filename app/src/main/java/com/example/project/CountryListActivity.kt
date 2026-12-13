package com.example.project

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.project.databinding.ActivityCountryListBinding

class CountryListActivity : AppCompatActivity() {

    private var _binding: ActivityCountryListBinding? = null
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityCountryListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnItaly.setOnClickListener {
            openDishes("Италия", "#4CAF50")
        }
        binding.btnJapan.setOnClickListener {
            openDishes("Япония", "#F44336")
        }
        binding.btnFrance.setOnClickListener {
            openDishes("Франция", "#2196F3")
        }
        binding.btnMexico.setOnClickListener {
            openDishes("Мексика", "#FF9800")
        }
        binding.btnRussia.setOnClickListener {
            openDishes("Россия", "#E91E63")
        }

        binding.btnBack.setOnClickListener { finish() }
    }

    private fun openDishes(country: String, color: String) {
        startActivity(Intent(this, DishListActivity::class.java).apply {
            putExtra("country", country)
            putExtra("color", color)
        })
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}