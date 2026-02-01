package com.projectx.testproject.presentation.fragments

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.widget.addTextChangedListener
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.projectx.testproject.R
import com.projectx.testproject.databinding.FragmentLoginBinding
import com.projectx.testproject.viewmodel.LoginViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch


class LoginFragment : Fragment() {

    private var _binding: FragmentLoginBinding? = null
    private val binding get() = _binding!!

    private val viewModel: LoginViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentLoginBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        hideBottomMenu()
        setupInputs()
        observeViewModel()
        setupClicks()
    }

    private fun setupInputs() {
        binding.etLogin.addTextChangedListener {
            viewModel.onEmailChanged(it.toString())
        }

        binding.etPassword.addTextChangedListener {
            viewModel.onPasswordChanged(it.toString())
        }
    }

    private fun observeViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.isLoginEnabled.collect { enabled ->
                binding.btnEnter.isEnabled = enabled
            }
        }
    }

    private fun setupClicks() {

        binding.btnEnter.setOnClickListener {
            findNavController()
                .navigate(R.id.action_loginFragment_to_mainFragment)
        }

        binding.btnVk.setOnClickListener {
            openBrowser("https://vk.com/")
        }

        binding.btnOk.setOnClickListener {
            openBrowser("https://ok.ru/")
        }
    }

    private fun openBrowser(url: String) {
        startActivity(
            Intent(Intent.ACTION_VIEW, Uri.parse(url))
        )
    }

    private fun hideBottomMenu() {
        requireActivity()
            .findViewById<BottomNavigationView>(R.id.bottomNavigationView)
            ?.visibility = View.GONE
    }

    override fun onDestroyView() {
        super.onDestroyView()
        requireActivity()
            .findViewById<BottomNavigationView>(R.id.bottomNavigationView)
            ?.visibility = View.VISIBLE
        _binding = null
    }
}















