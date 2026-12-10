package com.example.umalogin.model

sealed class Routes (val route: String) {
    //Compact
    object loginCompact: Routes("logincompact")
    object registerCompact: Routes("registercompact")

    //Medium
    object loginMedium: Routes("loginmedium")
    object registerMedium: Routes("registermedium")

    //Expanded
    object loginExpanded: Routes("loginexpanded")
    object registerExpanded: Routes("registerexpanded")
}