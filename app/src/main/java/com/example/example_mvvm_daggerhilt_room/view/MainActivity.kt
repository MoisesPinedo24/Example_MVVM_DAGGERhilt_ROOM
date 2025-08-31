package com.example.example_mvvm_daggerhilt_room.view

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import com.example.example_mvvm_daggerhilt_room.databinding.ActivityMainBinding
import com.example.example_mvvm_daggerhilt_room.model.QuoteModel
import com.example.example_mvvm_daggerhilt_room.viewmodel.QuoteViewModel

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    private val quoteViewModel:QuoteViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)

        quoteViewModel.quoteModel.observe(this, Observer { currentQuete ->
            binding.tvQuote.text = currentQuete.quote
            binding.tvAuthor.text = currentQuete.author

        })
        binding.viewContainer.setOnClickListener{quoteViewModel.randomQuote() }
    }
}