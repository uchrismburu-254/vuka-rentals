package com.example.vukacarrental.ui.payment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.example.vukacarrental.R
import com.example.vukacarrental.data.model.Booking
import com.example.vukacarrental.data.repository.BookingRepository
import com.example.vukacarrental.data.api.RetrofitClient
import com.example.vukacarrental.data.repository.MpesaRepository
import com.example.vukacarrental.databinding.FragmentPaymentBinding
import com.example.vukacarrental.viewmodel.PaymentViewModel
import com.example.vukacarrental.viewmodel.PaymentViewModelFactory
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class PaymentFragment : Fragment() {

    private var _binding: FragmentPaymentBinding? = null
    private val binding get() = _binding!!

    private lateinit var viewModel: PaymentViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPaymentBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val apiService = RetrofitClient.darajaApi
        val repository = MpesaRepository(apiService)
        val factory = PaymentViewModelFactory(repository)
        viewModel = ViewModelProvider(this, factory)[PaymentViewModel::class.java]

        // Pre-fill test data
        val carPrice = arguments?.getDouble("carPrice") ?: 0.0
        binding.etPhoneNumber.setText("254740112204")
        binding.etAmount.setText(carPrice.toInt().toString())
        binding.etDuration.setText("24")

        binding.btnPay.setOnClickListener {
            val phone = binding.etPhoneNumber.text.toString()
            val amountStr = binding.etAmount.text.toString()
            val durationStr = binding.etDuration.text.toString()
            val carName = arguments?.getString("carName") ?: "Car"
            val carType = arguments?.getString("carType") ?: "Rental"
            val carPlate = arguments?.getString("carPlate") ?: ""

            if (phone.isNotEmpty() && amountStr.isNotEmpty() && durationStr.isNotEmpty()) {
                binding.progressBar.visibility = View.VISIBLE
                viewModel.pay(phone, amountStr.toDouble().toInt(), "Vuka-Rental-Ref", carName, carType, carPlate, durationStr)
            } else {
                Toast.makeText(requireContext(), "Please fill all fields", Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnBackPayment.setOnClickListener {
            findNavController().navigateUp()
        }

        viewModel.paymentStatus.observe(viewLifecycleOwner) { result ->
            binding.progressBar.visibility = View.GONE
            result.onSuccess {
                // Add to "Active Bookings" (Repository)
                val carName = arguments?.getString("carName") ?: "Car"
                val carType = arguments?.getString("carType") ?: "Rental"
                val carPrice = arguments?.getDouble("carPrice") ?: 0.0
                val carImage = arguments?.getString("carImage")
                val durationHours = binding.etDuration.text.toString().toLongOrNull() ?: 1L
                
                val currentDate = SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date())
                val expiryTimestamp = System.currentTimeMillis() + (durationHours * 3600 * 1000)
                
                BookingRepository.addBooking(
                    Booking(
                        carId = (0..1000).random(),
                        carName = carName,
                        carType = carType,
                        price = carPrice,
                        imageUrl = carImage,
                        bookingDate = currentDate,
                        expiryTimestamp = expiryTimestamp,
                        status = "Confirmed"
                    )
                )

                Toast.makeText(requireContext(), "Payment Initialized: ${it.customerMessage}", Toast.LENGTH_LONG).show()
                findNavController().navigate(R.id.action_paymentFragment_to_dashboardFragment)
            }
            result.onFailure {
                Toast.makeText(requireContext(), "Payment error: ${it.message}", Toast.LENGTH_LONG).show()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
