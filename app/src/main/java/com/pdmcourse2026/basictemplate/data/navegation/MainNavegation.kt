package com.pdmcourse2026.basictemplate.data.navegation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.ui.NavDisplay
import androidx.lifecycle.viewmodel.compose.viewModel
import com.pdmcourse2026.basictemplate.screens.home.ResultScreen
import com.pdmcourse2026.basictemplate.screens.home.VoteScreen
import com.pdmcourse2026.basictemplate.screens.home.VoteViewModel

@Composable
fun MainNavigation() {
    val backStack = remember { mutableStateListOf<Routes>(Routes.Votes) }
    val viewModel: VoteViewModel = viewModel()

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryProvider = { key ->
            when(key) {
                is Routes.Votes -> NavEntry(key) {
                    VoteScreen(
                        onNavigateToResults = { backStack.add(Routes.Results) },
                        viewModel = viewModel
                    )
                }
                is Routes.Results -> NavEntry(key) {
                    ResultScreen(
                        onBack = { backStack.removeLastOrNull() },
                        viewModel = viewModel
                    )
                }
            }
        }
    )
}