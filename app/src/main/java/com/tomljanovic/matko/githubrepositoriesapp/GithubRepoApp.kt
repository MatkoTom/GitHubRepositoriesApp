package com.tomljanovic.matko.githubrepositoriesapp

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.rememberNavController
import com.tomljanovic.matko.githubrepositoriesapp.presentation.GithubRepoViewModel
import com.tomljanovic.matko.githubrepositoriesapp.presentation.navigation.AppNavigation
import com.tomljanovic.matko.githubrepositoriesapp.ui.theme.GitHubRepositoriesAppTheme

@Composable
fun GithubRepoApp() {
    GitHubRepositoriesAppTheme {
        val viewModel = hiltViewModel<GithubRepoViewModel>()
        val navController = rememberNavController()

        AppNavigation(
            navController = navController,
            viewModel = viewModel
        )
    }
}