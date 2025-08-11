package com.tomljanovic.matko.githubrepositoriesapp.domain.repository

import com.tomljanovic.matko.githubrepositoriesapp.domain.model.GithubRepo
import com.tomljanovic.matko.githubrepositoriesapp.util.Resource
import kotlinx.coroutines.flow.Flow

interface GithubRepository {
    fun getGithubRepoList(organization: String, isFromRemote: Boolean): Flow<Resource<List<GithubRepo>>>
}
