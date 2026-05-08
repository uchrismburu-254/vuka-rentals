package com.example.vukacarrental

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.vukacarrental.data.api.RetrofitClient
import com.example.vukacarrental.data.repository.MpesaRepository
import com.example.vukacarrental.databinding.ActivityMainBinding
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        // Navigation is handled by FragmentContainerView and nav_graph.xml
    }

    fun performSTKPush(phoneNumber: String, amount: Int) {
        val repository = MpesaRepository(RetrofitClient.darajaApi)
        
        lifecycleScope.launch {
            val result = repository.initiateSTKPush(phoneNumber, amount, "Vuka-Rental")
            result.onSuccess {
                Toast.makeText(this@MainActivity, "Prompt sent to $phoneNumber", Toast.LENGTH_LONG).show()
            }.onFailure {
                Toast.makeText(this@MainActivity, "Error: ${it.message}", Toast.LENGTH_LONG).show()
            }
        }
    }
}
