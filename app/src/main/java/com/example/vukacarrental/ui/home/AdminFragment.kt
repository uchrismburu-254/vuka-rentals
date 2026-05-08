package com.example.vukacarrental.ui.home

import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.vukacarrental.databinding.FragmentAdminBinding

import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.lifecycle.lifecycleScope
import coil.load
import com.example.vukacarrental.data.api.RetrofitClient
import com.example.vukacarrental.data.model.CarResponse
import com.example.vukacarrental.data.repository.CarRepository
import kotlinx.coroutines.launch

class AdminFragment : Fragment() {

    private var _binding: FragmentAdminBinding? = null
    private val binding get() = _binding!!

    private var selectedImageUri: Uri? = null

    private val pickImageLauncher = registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        uri?.let {
            selectedImageUri = it
            binding.ivCarPreview.visibility = View.VISIBLE
            binding.ivCarPreview.load(it)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAdminBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        val apiService = RetrofitClient.instance

        binding.btnSelectImage.setOnClickListener {
            pickImageLauncher.launch("image/*")
        }

        binding.btnAddFleet.setOnClickListener {
            val name = binding.etCarName.text.toString()
            val type = binding.etCarType.text.toString()
            val priceStr = binding.etCarPrice.text.toString()
            val imageUrl = selectedImageUri?.toString() ?: ""
            val description = binding.etCarDescription.text.toString()

            if (name.isNotEmpty() && type.isNotEmpty() && priceStr.isNotEmpty()) {
                val car = CarResponse(0, name, type, priceStr.toDouble(), imageUrl, description)
                
                lifecycleScope.launch {
                    try {
                        // Always add to local repository first so it appears in Browse Cars
                        CarRepository.addCar(car)
                        
                        val response = apiService.addCar(car)
                        if (response.isSuccessful) {
                            Toast.makeText(requireContext(), "Car added to fleet!", Toast.LENGTH_SHORT).show()
                            clearFields()
                        } else {
                            Toast.makeText(requireContext(), "Car added locally (API Offline)", Toast.LENGTH_SHORT).show()
                            clearFields()
                        }
                    } catch (e: Exception) {
                        Toast.makeText(requireContext(), "Car added locally (Offline)", Toast.LENGTH_SHORT).show()
                        clearFields()
                    }
                }
            } else {
                Toast.makeText(requireContext(), "Please fill name, type and price", Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnBack.setOnClickListener {
            requireActivity().onBackPressedDispatcher.onBackPressed()
        }
    }

    private fun clearFields() {
        binding.etCarName.text?.clear()
        binding.etCarType.text?.clear()
        binding.etCarPrice.text?.clear()
        selectedImageUri = null
        binding.ivCarPreview.visibility = View.GONE
        binding.etCarDescription.text?.clear()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
