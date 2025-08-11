package com.tomljanovic.matko.githubrepositoriesapp.presentation.navigation

import com.tomljanovic.matko.githubrepositoriesapp.domain.model.GithubRepo
import kotlinx.serialization.Serializable

// Navigation routes

@Serializable
object RepoList

@Serializable
data class RepoDetails(val githubRepo: GithubRepo)