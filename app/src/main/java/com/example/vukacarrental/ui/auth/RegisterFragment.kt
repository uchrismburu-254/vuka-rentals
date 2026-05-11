package com.example.vukacarrental.ui.auth

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.vukacarrental.R
import com.example.vukacarrental.databinding.FragmentRegisterBinding
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase

class RegisterFragment : Fragment() {

    private var _binding: FragmentRegisterBinding? = null
    private val binding get() = _binding!!
    private lateinit var auth: FirebaseAuth

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentRegisterBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        auth = FirebaseAuth.getInstance()

        binding.btnRegister.setOnClickListener {
            val name = binding.etFullName.text.toString().trim()
            val email = binding.etEmailRegister.text.toString().trim()
            val phone = binding.etPhone.text.toString().trim()
            val password = binding.etPasswordRegister.text.toString().trim()

            android.util.Log.d("RegisterFragment", "Register clicked: $email")

            if (name.isNotEmpty() && email.isNotEmpty() && phone.isNotEmpty() && password.isNotEmpty()) {
                auth.createUserWithEmailAndPassword(email, password)
                    .addOnCompleteListener { task ->
                        if (task.isSuccessful) {
                            android.util.Log.d("RegisterFragment", "Register success")
                            val userId = auth.currentUser?.uid
                            val userMap = hashMapOf(
                                "name" to name,
                                "email" to email,
                                "phone" to phone,
                                "role" to "investor"
                            )
                            
                            if (userId != null) {
                                FirebaseDatabase.getInstance().getReference("investors")
                                    .child(userId)
                                    .setValue(userMap)
                                    .addOnSuccessListener {
                                        if (isAdded) {
                                            Toast.makeText(requireContext(), "Registration Successful", Toast.LENGTH_SHORT).show()
                                            findNavController().navigate(R.id.action_registerFragment_to_loginFragment)
                                        }
                                    }
                                    .addOnFailureListener { e ->
                                        if (isAdded) {
                                            Toast.makeText(requireContext(), "Database Error: ${e.message}", Toast.LENGTH_LONG).show()
                                        }
                                    }
                            }
                        } else {
                            val errorMsg = task.exception?.message ?: "Unknown error"
                            android.util.Log.e("RegisterFragment", "Register failed: $errorMsg")
                            if (isAdded) {
                                Toast.makeText(context, "Registration Error: $errorMsg", Toast.LENGTH_LONG).show()
                            }
                        }
                    }
            } else {
                Toast.makeText(requireContext(), "All fields are required", Toast.LENGTH_SHORT).show()
            }
        }

        binding.tvGoToLogin.setOnClickListener {
            findNavController().navigate(R.id.action_registerFragment_to_loginFragment)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
