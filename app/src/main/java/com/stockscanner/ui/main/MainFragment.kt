package com.stockscanner.ui.main

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Observer
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.google.android.material.snackbar.Snackbar
import com.stockscanner.R
import com.stockscanner.databinding.FragmentMainBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

/**
 * Minimal MVP MainFragment
 * Shows: user identifier, Run Scan button, Configure button, status/error messages.
 * Advanced progress tracking & results list temporarily removed (will return in later task).
 */
@AndroidEntryPoint
class MainFragment : Fragment() {

    private var _binding: FragmentMainBinding? = null
    private val binding get() = _binding!!

    private val viewModel: MainViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMainBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupMinimalUI()
        observeMinimalState()
        // Kick off initial lightweight loads
        lifecycleScope.launch { viewModel.refreshData() }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    private fun setupMinimalUI() {
        binding.toolbar.setTitle(R.string.app_name)
        binding.toolbar.setOnMenuItemClickListener { item ->
            if (item.itemId == R.id.action_settings) {
                findNavController().navigate(R.id.action_main_to_configuration)
                true
            } else false
        }

        binding.buttonConfiguration.setOnClickListener {
            findNavController().navigate(R.id.action_main_to_configuration)
        }

        binding.buttonRunScan.setOnClickListener {
            // Launch scan if not already running
            lifecycleScope.launch { viewModel.startWeeklyScan() }
        }

        // Hide currently unused advanced views
        binding.cardScanProgress.visibility = View.GONE
        binding.recyclerViewResults.visibility = View.GONE
        binding.textViewResultsHeader.visibility = View.GONE
        binding.textViewNoResults.visibility = View.GONE
        binding.progressBarScan.visibility = View.GONE
        binding.textViewScanProgress.visibility = View.GONE
    }

    private fun observeMinimalState() {
        // User info
        viewModel.userInfo.observe(viewLifecycleOwner, Observer { info ->
            binding.textViewUserId.text = info?.username ?: getString(R.string.unknown_user)
        })

        // Loading / scan state
        viewModel.isLoading.observe(viewLifecycleOwner, Observer { loading ->
            binding.progressBar.visibility = if (loading) View.VISIBLE else View.GONE
        })

        // Status messages
        viewModel.statusMessage.observe(viewLifecycleOwner, Observer { msg ->
            if (!msg.isNullOrBlank()) {
                binding.textViewStatus.visibility = View.VISIBLE
                binding.textViewStatus.text = msg
            } else {
                binding.textViewStatus.visibility = View.GONE
            }
        })

        // Error / success feedback
        viewModel.errorMessage.observe(viewLifecycleOwner, Observer { err ->
            if (!err.isNullOrBlank()) {
                Snackbar.make(binding.root, err, Snackbar.LENGTH_LONG).show()
            }
        })
        viewModel.successMessage.observe(viewLifecycleOwner, Observer { msg ->
            if (!msg.isNullOrBlank()) {
                Snackbar.make(binding.root, msg, Snackbar.LENGTH_SHORT).show()
            }
        })
    }
}