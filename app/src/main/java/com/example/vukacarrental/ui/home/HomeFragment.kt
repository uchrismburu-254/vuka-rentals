package com.example.vukacarrental.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.vukacarrental.R
import com.example.vukacarrental.data.api.RetrofitClient
import com.example.vukacarrental.data.model.CarResponse
import com.example.vukacarrental.databinding.FragmentHomeBinding
import com.example.vukacarrental.viewmodel.HomeViewModel
import com.example.vukacarrental.viewmodel.HomeViewModelFactory
import com.example.vukacarrental.ui.home.CarAdapter

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: HomeViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val factory = HomeViewModelFactory(RetrofitClient.instance)
        viewModel = ViewModelProvider(this, factory)[HomeViewModel::class.java]

        setupRecyclerView()
        observeViewModel()
    }

    private fun setupRecyclerView() {
        binding.rvCars.layoutManager = LinearLayoutManager(requireContext())
    }

    private fun observeViewModel() {
        viewModel.cars.observe(viewLifecycleOwner) { cars ->
            binding.rvCars.adapter = CarAdapter(cars) { car ->
                val bundle = Bundle().apply {
                    putString("carName", car.name)
                    putString("carType", car.type)
                    putDouble("carPrice", car.pricePerDay)
                    putString("carImage", car.imageUrl)
                    putStringArrayList("carImages", ArrayList(car.images ?: emptyList()))
                    putString("carDescription", car.description)
                    putString("carPlate", car.plate)
                }
                findNavController().navigate(R.id.action_homeFragment_to_carDetailFragment, bundle)
            }
        }

        viewModel.error.observe(viewLifecycleOwner) { errorMsg ->
            if (errorMsg.isNotEmpty()) {
                Toast.makeText(requireContext(), errorMsg, Toast.LENGTH_SHORT).show()
            }
        }

        viewModel.isLoading.observe(viewLifecycleOwner) { isLoading ->
            binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
