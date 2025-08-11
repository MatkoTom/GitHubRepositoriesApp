package com.tomljanovic.matko.githubrepositoriesapp.data.remote

import com.tomljanovic.matko.githubrepositoriesapp.data.remote.dto.GithubRepoResponse
import com.tomljanovic.matko.githubrepositoriesapp.util.Const
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query
import retrofit2.http.Url

interface RepoService {
    // When fetching repos they will be sorted by the "updated_at" field in descending order
    @GET(Const.Api.REPOS)
    suspend fun getSquareRepos(
        @Path(Const.Api.ORG) organization: String,
        @Query(Const.Api.SORT) sort: String = "updated",
        @Query(Const.Api.DIRECTION) direction: String = "desc"
    ): Response<List<GithubRepoResponse>>

    // This is used to handle the header URL when fetching the next page of data
    @GET
    suspend fun getPagedData(
        @Url url: String
    ): Response<List<GithubRepoResponse>>

    companion object {
        const val BASE_URL = "https://api.github.com"
    }
}