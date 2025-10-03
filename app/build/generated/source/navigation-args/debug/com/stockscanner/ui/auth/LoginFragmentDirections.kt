package com.stockscanner.ui.auth

import androidx.navigation.ActionOnlyNavDirections
import androidx.navigation.NavDirections
import com.stockscanner.R

public class LoginFragmentDirections private constructor() {
  public companion object {
    public fun actionLoginToMain(): NavDirections =
        ActionOnlyNavDirections(R.id.action_login_to_main)
  }
}
