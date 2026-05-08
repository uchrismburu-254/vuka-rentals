package com.example.vukacarrental.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.vukacarrental.R
import com.example.vukacarrental.databinding.FragmentCarDetailBinding
import com.google.android.material.tabs.TabLayoutMediator

class CarDetailFragment : Fragment() {

    private var _binding: FragmentCarDetailBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCarDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        val carName = arguments?.getString("carName") ?: "Toyota Land Cruiser V8"
        val carType = arguments?.getString("carType") ?: "SUV"
        val carPrice = arguments?.getDouble("carPrice") ?: 15000.0
        val carImage = arguments?.getString("carImage")
        val carImages = arguments?.getStringArrayList("carImages") ?: arrayListOf<String>()
        val carDescription = arguments?.getString("carDescription") ?: "The King of the Road. Absolute Power, Unmatched Presence."
        
        binding.tvCarNameDetail.text = carName
        binding.tvCarTypeDetail.text = carType
        binding.tvCarPriceDetail.text = "KES $carPrice/day"
        binding.tvCarDescriptionDetail.text = carDescription

        // If carImages is empty but carImage exists, use carImage as the single item
        val displayImages = if (carImages.isNotEmpty()) {
            carImages
        } else if (carImage != null) {
            listOf(carImage)
        } else {
            emptyList()
        }

        if (displayImages.isNotEmpty()) {
            val adapter = ImageSliderAdapter(displayImages)
            binding.vpCarImages.adapter = adapter
            
            TabLayoutMediator(binding.tlDots, binding.vpCarImages) { _, _ -> 
                // Tabs are just used for dots indicator
            }.attach()
        }
        
        binding.btnBookNowDetail.setOnClickListener {
            val bundle = Bundle().apply {
                putString("carName", carName)
                putString("carType", carType)
                putDouble("carPrice", carPrice)
                putString("carImage", carImage)
                putString("carPlate", arguments?.getString("carPlate"))
            }
            findNavController().navigate(R.id.action_carDetailFragment_to_paymentFragment, bundle)
        }

        binding.btnBackDetail.setOnClickListener {
            findNavController().navigateUp()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
