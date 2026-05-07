package com.example.appcounter

import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.appcounter.databinding.ActivityMainBinding
import kotlinx.coroutines.launch
import kotlin.getValue

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val viewModel: CounterViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.incrementBtn.setOnClickListener {
            viewModel.increment()
        }

        binding.decrementBtn.setOnClickListener {
            val isSuccess = viewModel.decrement()
            if (!isSuccess) {
                Toast.makeText(this, "Counter value cannot be less than zero", Toast.LENGTH_SHORT).show()
            }
        }

        lifecycleScope.launch {
            viewModel.counter.collect { currentValue ->
                binding.counterTv.text = currentValue.toString()
            }
        }
    }
}