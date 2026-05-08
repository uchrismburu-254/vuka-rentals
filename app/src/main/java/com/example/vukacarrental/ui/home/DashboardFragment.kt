package com.example.vukacarrental.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.vukacarrental.R
import com.example.vukacarrental.databinding.FragmentDashboardBinding
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.repeatOnLifecycle
import com.example.vukacarrental.viewmodel.DashboardViewModel
import kotlinx.coroutines.launch

class DashboardFragment : Fragment() {

    private var _binding: FragmentDashboardBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: DashboardViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDashboardBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        viewModel = ViewModelProvider(this)[DashboardViewModel::class.java]
        
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.bookings.collect { bookings ->
                    if (bookings.isNotEmpty()) {
                        binding.tvCartBadge.visibility = View.VISIBLE
                        binding.tvCartBadge.text = bookings.size.toString()
                    } else {
                        binding.tvCartBadge.visibility = View.GONE
                    }
                }
            }
        }

        binding.btnCart.setOnClickListener {
            findNavController().navigate(R.id.action_dashboardFragment_to_myBookingsFragment)
        }

        binding.btnExploreCars.setOnClickListener {
            findNavController().navigate(R.id.action_dashboardFragment_to_homeFragment)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
