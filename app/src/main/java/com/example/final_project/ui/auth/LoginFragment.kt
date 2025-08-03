package com.example.final_project.ui.auth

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

        binding.emailInput.doAfterTextChanged { checkFields() }
        binding.passwordInput.doAfterTextChanged { checkFields() }

        binding.btnLogin.setOnClickListener {
            val email = binding.emailInput.text.toString()
            val password = binding.passwordInput.text.toString()

            if (viewModel.login(email, password)) {
                findNavController().navigate(R.id.action_login_to_main_nav)
            } else {
                binding.tvStatus.text = "Login Failed. Please check your credentials."
            }
        }
    }

    private fun checkFields() {
        val email = binding.emailInput.text.toString()
        val password = binding.passwordInput.text.toString()
        binding.btnLogin.isEnabled = email.isNotBlank() && password.isNotBlank()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
