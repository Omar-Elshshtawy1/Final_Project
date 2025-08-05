package com.example.final_project.ui.auth

import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.example.final_project.R
import com.example.final_project.databinding.FragmentRegisterBinding
import com.example.final_project.view_model.AuthViewModel

class RegisterFragment : Fragment() {
    private var _binding: FragmentRegisterBinding? = null
    private val binding get() = _binding!!

    private lateinit var viewModel: AuthViewModel

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentRegisterBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        viewModel = ViewModelProvider(requireActivity())[AuthViewModel::class.java]

        binding.btnRegister.setOnClickListener {
            val username = binding.usernameInput.text.toString()
            val email = binding.RemailInput.text.toString()
            val password = binding.RpasswordInput.text.toString()
            val confirmPassword= binding.confirmPasswordInput.text.toString()
            var isValid= true
            if (username.isBlank()) {
                binding.usernameInput.setHintTextColor(Color.RED)
                binding.usernameInput.setHint("Please Enter your Name")

                isValid = false
            }
            if (email.isBlank()) {
                binding.RemailInput.setHintTextColor(Color.RED)
                binding.RemailInput.setHint("Please Enter your Email")

                isValid = false
            }else if (!(email.endsWith("@gmail.com"))) {
                Toast.makeText(this.context, "Please Enter a Valid Email", Toast.LENGTH_SHORT).show()
                isValid = false
            }

            if (password.isBlank()) {
                binding.RpasswordInput.setHintTextColor(Color.RED)
                binding.RpasswordInput.setHint("Please Enter your Password")

                isValid = false
            }
            if (confirmPassword.isBlank()) {
                binding.confirmPasswordInput.setHintTextColor(Color.RED)
                binding.confirmPasswordInput.setHint("Please Confirm your Password")

                isValid = false
            }

            if(password != confirmPassword){
                binding.matchPassword.text="Please match your Password"
                isValid=false
            }

            if (isValid) {
                findNavController().navigate(R.id.action_register_to_login)
            }

            viewModel.register(username, email, password,confirmPassword)
        }
        binding.tvToLogin.setOnClickListener {
            findNavController().navigate(R.id.action_register_to_login)
        }
    }



    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
