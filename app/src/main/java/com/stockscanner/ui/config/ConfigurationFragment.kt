package com.stockscanner.ui.config

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.google.android.material.snackbar.Snackbar
import com.stockscanner.R
import com.stockscanner.databinding.FragmentConfigurationBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

/**
 * Minimal MVP Configuration Fragment
 * Provides: watchlist (comma-separated), email input, save button, navigation to main.
 * All advanced features intentionally removed (MACD params, per-ticker chips, SMTP details UI, etc.).
 */
@AndroidEntryPoint
class ConfigurationFragment : Fragment() {

    private var _binding: FragmentConfigurationBinding? = null
    private val binding get() = _binding!!

    private val viewModel: ConfigurationViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentConfigurationBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupMinimalUI()
        observeUiState()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    private fun setupMinimalUI() {
        binding.etWatchlist.addTextChangedListener(SimpleTextWatcher { viewModel.updateTickers(it) })
        binding.etEmail.addTextChangedListener(SimpleTextWatcher { viewModel.updateEmailAddress(it) })
        binding.btnSaveConfiguration.setOnClickListener { viewModel.saveConfiguration() }
        binding.btnGoToMain.setOnClickListener { findNavController().navigate(R.id.action_config_to_main) }
    }

    private fun observeUiState() {
        lifecycleScope.launch {
            viewModel.uiState.collect { state ->
                binding.btnSaveConfiguration.isEnabled = !state.isSaving && !state.isLoading
                if (binding.etWatchlist.text.isNullOrBlank() && state.tickers.isNotBlank()) {
                    binding.etWatchlist.setText(state.tickers)
                }
                if (binding.etEmail.text.isNullOrBlank() && state.emailAddress.isNotBlank()) {
                    binding.etEmail.setText(state.emailAddress)
                }
                if (state.saveSuccess) {
                    showSuccessMessage(getString(R.string.configuration_saved))
                    viewModel.clearSaveSuccess()
                }
                state.error?.let {
                    showErrorMessage(it)
                    viewModel.clearError()
                }
            }
        }
    }

    private fun showErrorMessage(message: String) {
        Snackbar.make(binding.root, message, Snackbar.LENGTH_LONG).show()
    }

    private fun showSuccessMessage(message: String) {
        Snackbar.make(binding.root, message, Snackbar.LENGTH_SHORT).show()
    }
}

private class SimpleTextWatcher(val onChange: (String) -> Unit) : android.text.TextWatcher {
    override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
    override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
    override fun afterTextChanged(s: android.text.Editable?) { onChange(s?.toString() ?: "") }
}
 