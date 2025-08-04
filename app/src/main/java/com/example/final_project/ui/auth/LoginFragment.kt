package com.example.final_project.ui.auth

import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.widget.doAfterTextChanged
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.example.final_project.R
import com.example.final_project.databinding.FragmentLoginBinding
import com.example.final_project.dp.SharedPreference
import com.example.final_project.view_model.AuthViewModel

class LoginFragment : Fragment() {
    private var _binding: FragmentLoginBinding? = null
    private val binding get() = _binding!!

    private lateinit var viewModel: AuthViewModel

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentLoginBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        viewModel = ViewModelProvider(requireActivity())[AuthViewModel::class.java]
        val sharedPref= SharedPreference(view.context)

        binding.btnLogin.setOnClickListener {
            val email = binding.emailInput.text.toString()
            val password = binding.passwordInput.text.toString()
            var isValid =true

            if (email.isBlank()) {
                binding.emailInput.setHintTextColor(Color.RED)
                binding.emailInput.setHint("Please Enter your Email")
                isValid = false
            }

            if (password.isBlank()) {
                binding.passwordInput.setHintTextColor(Color.RED)
                binding.passwordInput.setHint("Please Enter your Password")

                isValid = false
            }

            if (isValid) {
                if(email == sharedPref.getEmail() && password==sharedPref.getPassword()){
                findNavController().navigate(R.id.action_login_to_main_nav)
                }else{

                    binding.loginError.text="Enter a Valid Credentials"

                }
            }
        }

        binding.toRegister.setOnClickListener {
            findNavController().navigate(R.id.action_login_to_register)
        }
    }



    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
