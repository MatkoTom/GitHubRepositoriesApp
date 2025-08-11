package com.tomljanovic.matko.githubrepositoriesapp.presentation.repo_list

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.tomljanovic.matko.githubrepositoriesapp.R
import com.tomljanovic.matko.githubrepositoriesapp.domain.model.GithubRepo
import com.tomljanovic.matko.githubrepositoriesapp.presentation.GithubRepoViewModel
import com.tomljanovic.matko.githubrepositoriesapp.presentation.components.cards.GithubRepoCard
import com.tomljanovic.matko.githubrepositoriesapp.presentation.components.utils.ErrorPopup
import com.tomljanovic.matko.githubrepositoriesapp.presentation.components.utils.GithubRepoTopBar
import com.tomljanovic.matko.githubrepositoriesapp.presentation.components.utils.LoadingDialog

@Composable
fun GithubRepoListScreen(
    modifier: Modifier = Modifier,
    onRepoClick: (GithubRepo) -> Unit,
    viewModel: GithubRepoViewModel
) {
    val state by viewModel.repoState.collectAsStateWithLifecycle()
    var isPullRefreshing by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            GithubRepoTopBar(
                title = stringResource(R.string.github_repositories),
                showBackArrow = false,
                onBackPress = { }
            )
        }
    ) { innerPadding ->
        LaunchedEffect(key1 = Unit) {
            // Fetch all repos from square organization
            viewModel.getGithubRepos(organization = "square", fetchFromRemote = true)
        }

        Column(modifier = Modifier.padding(innerPadding)) {
            Text(
                text = stringResource(R.string.square),
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(start = 16.dp, bottom = 8.dp)
            )

            // This box will contain various composables that will be displayed depending on the state
            // of the data.
            Box(
                modifier = modifier
                    .fillMaxSize()
            ) {
                if (state.githubRepoList.isEmpty() && !state.isLoading && !isPullRefreshing) {
                    Text(
                        text = stringResource(R.string.no_data),
                        modifier = Modifier
                            .padding(all = 16.dp)
                            .align(Alignment.Center),
                        textAlign = TextAlign.Center
                    )
                }

                GithubRepoList(
                    githubRepos = state.githubRepoList,
                    onRepoClick = onRepoClick,
                    onRefresh = {
                        isPullRefreshing = true
                        viewModel.getGithubRepos(organization = "square", fetchFromRemote = true)
                    },
                    isRefreshing = isPullRefreshing
                )

                if (state.isLoading && !isPullRefreshing) {
                    LoadingDialog()
                } else {
                    isPullRefreshing = false
                }

                if (state.error.isNotEmpty()) {
                    ErrorPopup(
                        errorText = state.error,
                        onDismiss = {
                            viewModel.dismissPopup()
                        }
                    )
                }
            }
        }
    }
}

// A Lazy column enclosed inside of a PullToRefreshBox to handle data refreshing manually
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GithubRepoList(
    modifier: Modifier = Modifier,
    githubRepos: List<GithubRepo>,
    onRepoClick: (GithubRepo) -> Unit,
    onRefresh: () -> Unit = {},
    isRefreshing: Boolean = false
) {
    PullToRefreshBox(
        onRefresh = { onRefresh() },
        isRefreshing = isRefreshing,
        modifier = modifier
    ) {
        LazyColumn(modifier = modifier.fillMaxSize()) {
            items(githubRepos) { repo ->
                GithubRepoItem(
                    githubRepo = repo,
                    onRepoClick = onRepoClick
                )
            }
        }
    }
}

@Composable
fun GithubRepoItem(
    githubRepo: GithubRepo,
    onRepoClick: (GithubRepo) -> Unit
) {
    GithubRepoCard(
        githubRepo = githubRepo,
        onRepoClick = onRepoClick
    )
}