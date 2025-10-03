package com.stockscanner.ui.config

import androidx.navigation.ActionOnlyNavDirections
import androidx.navigation.NavDirections
import com.stockscanner.R

public class ConfigurationFragmentDirections private constructor() {
  public companion object {
    public fun actionConfigToMain(): NavDirections =
        ActionOnlyNavDirections(R.id.action_config_to_main)
  }
}
