package com.example.project

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import androidx.lifecycle.lifecycleScope
import com.example.project.databinding.ActivityDishListBinding
import com.example.project.databinding.ItemDishBinding
import kotlinx.coroutines.launch

class DishListActivity : AppCompatActivity() {

    private var _binding: ActivityDishListBinding? = null
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityDishListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val country = intent.getStringExtra("country") ?: "Италия"
        val colorHex = intent.getStringExtra("color") ?: "#4CAF50"

        binding.tvCountryName.text = country


        window.statusBarColor = Color.parseColor(colorHex)

        val (dishes, descriptions) = getDishesForCountry(country)

        if (dishes.isEmpty()) {
            binding.tvEmpty.isVisible = true
            binding.llDishes.isVisible = false
        } else {
            binding.tvEmpty.isVisible = false
            binding.llDishes.isVisible = true

            dishes.forEachIndexed { index, dishName ->
                val itemBinding = ItemDishBinding.inflate(
                    LayoutInflater.from(this), binding.llDishes, false
                )
                itemBinding.tvDishName.text = dishName
                itemBinding.tvDishDescription.text = descriptions[index]

                lifecycleScope.launch {
                    val isFav = FavoritesRepository.isFavorite(dishName)
                    itemBinding.btnFavorite.setImageResource(
                        if (isFav) R.drawable.ic_heart_filled else R.drawable.ic_heart
                    )
                }


                itemBinding.btnFavorite.setOnClickListener { btn ->
                    val button = btn as ImageButton


                    lifecycleScope.launch {
                        val isFav = FavoritesRepository.isFavorite(dishName)
                        if (isFav) {
                            FavoritesRepository.remove(dishName)
                            button.setImageResource(R.drawable.ic_heart)
                        } else {
                            FavoritesRepository.add(dishName)
                            button.setImageResource(R.drawable.ic_heart_filled)
                        }
                    }
                }

                binding.llDishes.addView(itemBinding.root)
            }
        }

        binding.btnBack.setOnClickListener { finish() }
    }

    private fun getDishesForCountry(country: String): Pair<Array<String>, Array<String>> {
        return when (country) {
            "Италия" -> resources.getStringArray(R.array.italy_dishes) to
                    resources.getStringArray(R.array.italy_descriptions)
            "Япония" -> resources.getStringArray(R.array.japan_dishes) to
                    resources.getStringArray(R.array.japan_descriptions)
            "Франция" -> resources.getStringArray(R.array.france_dishes) to
                    resources.getStringArray(R.array.france_descriptions)
            "Мексика" -> resources.getStringArray(R.array.mexico_dishes) to
                    resources.getStringArray(R.array.mexico_descriptions)
            "Россия" -> resources.getStringArray(R.array.russia_dishes) to
                    resources.getStringArray(R.array.russia_descriptions)
            else -> emptyArray<String>() to emptyArray<String>()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}