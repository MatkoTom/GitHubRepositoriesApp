package com.tomljanovic.matko.githubrepositoriesapp

import com.tomljanovic.matko.githubrepositoriesapp.domain.model.GithubRepo

object TestUtils {
    val testRepos = listOf(
        GithubRepo(
            name = "Test Repo",
            description = "This is a test repo",
            url = "https://github.com/testuser/testrepo"
        ),
        GithubRepo(
            name = "Test Repo 2",
            description = "This is a test repo 2",
            url = "https://github.com/testuser/testrepo2"
        ),
        GithubRepo(
            name = "Test Repo 3",
            description = "This is a test repo 3",
            url = "https://github.com/testuser/testrepo3"
        )
    )
}