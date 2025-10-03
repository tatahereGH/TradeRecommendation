package com.stockscanner.ui.main

import androidx.navigation.ActionOnlyNavDirections
import androidx.navigation.NavDirections
import com.stockscanner.R

public class MainFragmentDirections private constructor() {
  public companion object {
    public fun actionMainToConfiguration(): NavDirections =
        ActionOnlyNavDirections(R.id.action_main_to_configuration)

    public fun actionMainToLogin(): NavDirections =
        ActionOnlyNavDirections(R.id.action_main_to_login)
  }
}
