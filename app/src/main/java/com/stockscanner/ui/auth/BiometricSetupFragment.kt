package com.stockscanner.ui.auth

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import com.google.android.material.snackbar.Snackbar
import com.stockscanner.R
import com.stockscanner.data.repository.AuthenticationRepository
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * Biometric enrollment & fallback credential setup screen.
 * Covers FR-034 (biometric enrollment) and part of FR-006 (fallback auth preparedness).
 */
@AndroidEntryPoint
class BiometricSetupFragment : Fragment() {

    @Inject lateinit var authRepository: AuthenticationRepository

    private val viewModel: BiometricSetupViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_biometric_setup, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        // TODO: Wire view bindings once view binding / compose decision finalized
        observeState()
    }

    private fun observeState() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.uiEvents.collect { event ->
                when(event) {
                    is BiometricSetupEvent.ShowMessage -> showMessage(event.message)
                    BiometricSetupEvent.EnrollmentComplete -> showMessage(getString(R.string.biometric_enrollment_complete))
                }
            }
        }
    }

    private fun showMessage(message: String) {
        view?.let { Snackbar.make(it, message, Snackbar.LENGTH_LONG).show() }
    }
}
