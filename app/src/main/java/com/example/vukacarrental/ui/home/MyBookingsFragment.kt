package com.example.vukacarrental.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.vukacarrental.databinding.FragmentMyBookingsBinding
import com.example.vukacarrental.viewmodel.DashboardViewModel
import kotlinx.coroutines.launch

class MyBookingsFragment : Fragment() {

    private var _binding: FragmentMyBookingsBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: DashboardViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMyBookingsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        viewModel = ViewModelProvider(this)[DashboardViewModel::class.java]
        
        binding.rvMyBookingsList.layoutManager = LinearLayoutManager(requireContext())

        lifecycleScope.launch {
            viewModel.bookings.collect { bookings ->
                if (bookings.isEmpty()) {
                    binding.tvNoBookings.visibility = View.VISIBLE
                    binding.rvMyBookingsList.visibility = View.GONE
                } else {
                    binding.tvNoBookings.visibility = View.GONE
                    binding.rvMyBookingsList.visibility = View.VISIBLE
                    binding.rvMyBookingsList.adapter = BookingAdapter(bookings) { booking ->
                        viewModel.removeBooking(booking)
                    }
                }
            }
        }

        binding.btnBackBookings.setOnClickListener {
            findNavController().navigateUp()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
