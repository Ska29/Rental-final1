package com.greenvalley.apartments

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.greenvalley.apartments.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.title.text = "Welcome to Green Valley Apartments"
        binding.subtitle.text = "Home Sweet Home"
    }
}
