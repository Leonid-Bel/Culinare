package com.example.project

import android.app.Application

class MyApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        FavoritesRepository.init(this)
    }
}