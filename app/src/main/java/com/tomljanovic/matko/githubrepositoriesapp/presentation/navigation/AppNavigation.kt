package com.tomljanovic.matko.githubrepositoriesapp.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.tomljanovic.matko.githubrepositoriesapp.domain.model.GithubRepo
import com.tomljanovic.matko.githubrepositoriesapp.presentation.GithubRepoViewModel
import com.tomljanovic.matko.githubrepositoriesapp.presentation.details.GithubRepoDetailsScreen
import com.tomljanovic.matko.githubrepositoriesapp.presentation.repo_list.GithubRepoListScreen
import com.tomljanovic.matko.githubrepositoriesapp.util.RepoType
import kotlin.reflect.typeOf

// Navigation routes. The initial screen will be RepoList which will show a list of repositories.
// The RepoDetails screen will show the details of a selected repository.
@Composable
fun AppNavigation(
    modifier: Modifier = Modifier,
    navController: NavHostController,
    viewModel: GithubRepoViewModel
) {
    NavHost(
        modifier = modifier,
        navController = navController,
        startDestination = RepoList
    ) {
        composable<RepoList> {
            GithubRepoListScreen(
                onRepoClick = { navController.navigate(route = RepoDetails(githubRepo = it)) },
                viewModel = viewModel
            )
        }

        composable<RepoDetails>(
            typeMap = mapOf(typeOf<GithubRepo>() to RepoType)
        ) { backStackEntry ->
            val repoDetail = backStackEntry.toRoute<RepoDetails>()

            GithubRepoDetailsScreen(
                githubRepo = repoDetail.githubRepo,
                onBackPressed = { navController.popBackStack() }
            )
        }
    }
}
