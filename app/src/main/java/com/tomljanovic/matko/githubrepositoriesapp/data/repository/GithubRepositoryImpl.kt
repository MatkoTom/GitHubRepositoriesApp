package com.tomljanovic.matko.githubrepositoriesapp.data.repository

import android.app.Application
import com.tomljanovic.matko.githubrepositoriesapp.R
import com.tomljanovic.matko.githubrepositoriesapp.data.local.GithubRepoDatabase
import com.tomljanovic.matko.githubrepositoriesapp.data.local.GithubRepoEntity
import com.tomljanovic.matko.githubrepositoriesapp.data.mappers.toGithubRepo
import com.tomljanovic.matko.githubrepositoriesapp.data.mappers.toGithubRepoEntity
import com.tomljanovic.matko.githubrepositoriesapp.data.remote.RepoService
import com.tomljanovic.matko.githubrepositoriesapp.domain.model.GithubRepo
import com.tomljanovic.matko.githubrepositoriesapp.domain.repository.GithubRepository
import com.tomljanovic.matko.githubrepositoriesapp.util.Resource
import com.tomljanovic.matko.githubrepositoriesapp.util.Utils
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import retrofit2.HttpException
import timber.log.Timber
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class GithubRepositoryImpl @Inject constructor(
    private val context: Application,
    private val repoService: RepoService,
    githubDb: GithubRepoDatabase
) : GithubRepository {
    private val githubDao = githubDb.dao
    private var nextUrl: String? = null

    /**
     * This is the main method for fetching and storing github remote repositories.
     *
     * Initially it emits a Loading state to indicate that the data is being fetched. Then it
     * attempts to fetch locally stored data and emit it to the caller. After that we are checking
     * if the locally stored data was empty and if the data should be fetched from remote. If both
     * conditions are true, we are going to attempt to fetch fresh data from the remote server. While
     * handling the response, we will also check for the Link header to see if there is a next page
     * of data available, for later use.
     *
     * If the response was successful and the body was not null, we will attempt to insert the data
     * to the local database and check if more data should be fetched. This is done by checking the
     * locally stored data with the remote data. If the last item in the remote data already exists
     * in the database, then all of the other pages are already inserted into the Room db.
     *
     * @param organization The name of the organization to fetch repositories for.
     * @param isFromRemote A boolean indicating whether the data is being fetched from remote or not.
     * Could be used with a swipe gesture to refresh the data.
     *
     * @return A Flow of Resource objects containing a list of GithubRepo objects.
     */
    override fun getGithubRepoList(
        organization: String,
        isFromRemote: Boolean
    ): Flow<Resource<List<GithubRepo>>> {
        return flow {
            emit(Resource.Loading(isLoading = true))

            val localRepos = githubDao.getLocalRepos()
            emit(Resource.Success(data = localRepos.map { it.toGithubRepo() }))

            // First check for internet connection before continuing, for custom handling
            if (!Utils.isInternetAvailable(context)) {
                emit(Resource.Error(message = context.getString(R.string.no_internet_connection)))
                emit(Resource.Loading(isLoading = false))
                return@flow
            }

            // Then check if db is empty and if the data should be fetched from remote
            val isDbEmpty = localRepos.isEmpty()
            val shouldLoadFromCache = (!isDbEmpty && !isFromRemote)
            if (shouldLoadFromCache) {
                emit(Resource.Loading(isLoading = false))
                return@flow
            }

            val remoteRepos = try {
                val response = repoService.getSquareRepos(organization = organization)

                if (response.isSuccessful) {
                    val remoteRepos = response.body()
                    if (remoteRepos != null) {
                        nextUrl = Utils.parseLinkHeader(response.headers()["Link"])
                    }
                    remoteRepos
                } else {
                    emit(Resource.Error(message = context.getString(R.string.unable_to_load_data_remote)))
                    null
                }
            } catch (e: HttpException) {
                Timber.e("Fetch error: ${e.message}")
                emit(Resource.Error(message = context.getString(R.string.unable_to_load_data_remote)))
                null
            } catch (e: IOException) {
                Timber.e("Fetch error local: ${e.message}")
                emit(Resource.Error(message = context.getString(R.string.unable_to_load_data_local)))
                null
            }

            remoteRepos?.let { repos ->
                var shouldLoadNextPage = false
                val repoEntities = repos.map { it.toGithubRepoEntity() }
                if (isDbEmpty || !localRepos.contains(repoEntities.last())) shouldLoadNextPage =
                    true

                insertDataPaged(
                    shouldLoadNextPage = shouldLoadNextPage,
                    repos = repoEntities
                )

                emit(
                    Resource.Success(
                        data = githubDao.getLocalRepos().map { it.toGithubRepo() })
                )
            }
            emit(Resource.Loading(isLoading = false))
        }
    }

    /**
     * This method will be used to handle fetched repo data. Initially it will try and insert the data
     * into the local database. After inserting data it will check if there is a next page of data
     * if the passed on boolean for fetching next set of data is set to true. If the boolean is true
     * we can safely assume that other pages need refreshing too.
     *
     * @param repos The list of GithubRepoResponse objects to be inserted into the local database.
     * @param shouldLoadNextPage A boolean indicating whether more data should be fetched from the remote server.
     */
    private suspend fun insertDataPaged(
        shouldLoadNextPage: Boolean,
        repos: List<GithubRepoEntity>
    ) {
        // Insert latest data to the local db
        githubDao.insertRepos(repos)

        // Check if more data should be fetched
        if (shouldLoadNextPage) {
            try {
                val response = nextUrl?.let { repoService.getPagedData(it) }
                nextUrl = Utils.parseLinkHeader(response?.headers()?.get("Link"))
                response?.body()
                    ?.let {
                        insertDataPaged(
                            shouldLoadNextPage = true,
                            repos = it.map { responseEntity -> responseEntity.toGithubRepoEntity() })
                    }
            } catch (e: HttpException) {
                Timber.e("Remote fetch error: ${e.message}")
            } catch (e: IOException) {
                Timber.e("Local fetch error: ${e.message}")
            }
        }
    }
}