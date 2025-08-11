package com.tomljanovic.matko.githubrepositoriesapp.presentation

import com.tomljanovic.matko.githubrepositoriesapp.domain.model.GithubRepo

// A custom state class for the GitHub repository list screen
data class GithubRepoState(
    val githubRepoList: List<GithubRepo> = emptyList(),
    val repo: GithubRepo? = null,
    val isLoading: Boolean = false,
    val error: String = ""
)