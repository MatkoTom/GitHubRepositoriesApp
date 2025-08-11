package com.tomljanovic.matko.githubrepositoriesapp.repository

import com.tomljanovic.matko.githubrepositoriesapp.TestUtils
import com.tomljanovic.matko.githubrepositoriesapp.data.local.GithubRepoDatabase
import com.tomljanovic.matko.githubrepositoriesapp.domain.model.GithubRepo
import com.tomljanovic.matko.githubrepositoriesapp.domain.repository.GithubRepository
import com.tomljanovic.matko.githubrepositoriesapp.util.Resource
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class FakeGithubRepositoryImpl @Inject constructor(
    private val githubRepoDatabase: GithubRepoDatabase
) : GithubRepository {
    override fun getGithubRepoList(
        organization: String,
        isFromRemote: Boolean
    ): Flow<Resource<List<GithubRepo>>> {
        return flow {
            emit(Resource.Loading(true))
            delay(500)

            emit(Resource.Success(data = TestUtils.testRepos))

            emit(Resource.Loading(false))
        }
    }
}