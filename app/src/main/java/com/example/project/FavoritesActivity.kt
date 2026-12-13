package com.example.project

import android.os.Bundle
import android.view.LayoutInflater
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import androidx.lifecycle.lifecycleScope
import com.example.project.databinding.ActivityFavoritesBinding
import com.example.project.databinding.ItemDishBinding
import kotlinx.coroutines.launch

class FavoritesActivity : AppCompatActivity() {

    private var _binding: ActivityFavoritesBinding? = null
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityFavoritesBinding.inflate(layoutInflater)
        setContentView(binding.root)


        lifecycleScope.launch {
            FavoritesRepository.getAll().collect { favoritesList ->

                binding.tvEmpty.isVisible = favoritesList.isEmpty()
                binding.llFavorites.isVisible = favoritesList.isNotEmpty()

                binding.llFavorites.removeAllViews()

                favoritesList.forEach { favoriteEntity ->
                    val itemBinding = ItemDishBinding.inflate(
                        LayoutInflater.from(this@FavoritesActivity), binding.llFavorites, false
                    )

                    itemBinding.tvDishName.text = favoriteEntity.dishName
                    itemBinding.tvDishDescription.text = "В избранном"
                    itemBinding.btnFavorite.setImageResource(R.drawable.ic_heart_filled)


                    itemBinding.btnFavorite.setOnClickListener {
                        lifecycleScope.launch {
                            FavoritesRepository.remove(favoriteEntity.dishName)
                        }
                    }

                    binding.llFavorites.addView(itemBinding.root)
                }
            }
        }

        binding.btnBack.setOnClickListener { finish() }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}