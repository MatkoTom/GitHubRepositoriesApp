package com.tomljanovic.matko.githubrepositoriesapp.data.mappers

import com.tomljanovic.matko.githubrepositoriesapp.data.local.GithubRepoEntity
import com.tomljanovic.matko.githubrepositoriesapp.data.remote.dto.GithubRepoResponse
import com.tomljanovic.matko.githubrepositoriesapp.domain.model.GithubRepo

fun GithubRepoEntity.toGithubRepo(): GithubRepo {
    return GithubRepo(
        name = name,
        description = description,
        url = url,
        avatarUrl = avatarUrl
    )
}

fun GithubRepoResponse.toGithubRepoEntity(): GithubRepoEntity {
    return GithubRepoEntity(
        id = id,
        name = name,
        description = description ?: "No description available",
        url = htmlUrl,
        avatarUrl = owner.avatarUrl ?: ""
    )
}