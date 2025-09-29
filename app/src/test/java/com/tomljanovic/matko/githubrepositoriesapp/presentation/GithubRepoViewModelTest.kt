package com.tomljanovic.matko.githubrepositoriesapp.presentation

import com.tomljanovic.matko.githubrepositoriesapp.domain.model.GithubRepo
import com.tomljanovic.matko.githubrepositoriesapp.repository.FakeGithubRepositoryImpl
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestCoroutineScheduler
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Test

class GithubRepoViewModelTest {
    private lateinit var viewModel: GithubRepoViewModel
    private lateinit var repository: FakeGithubRepositoryImpl

    private val testScheduler = TestCoroutineScheduler()
    private val testDispatcher = StandardTestDispatcher(testScheduler)

    @OptIn(ExperimentalCoroutinesApi::class)
    @Before
    fun setUp() {
        repository = FakeGithubRepositoryImpl()
        Dispatchers.setMain(testDispatcher)

        viewModel = GithubRepoViewModel(
            repository = repository
        )
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    @After
    fun after() {
        Dispatchers.resetMain()
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    @Test
    fun givenGithubRepos_whenGetGithubRepos_thenSuccess() =
        runTest {
            assert(viewModel.repoState.value.githubRepoList.isEmpty())

            viewModel.getGithubRepos("null-123456", true)
            advanceUntilIdle()

            assert(viewModel.repoState.value.githubRepoList.isNotEmpty())
            assert(
                viewModel.repoState.value.githubRepoList.contains(
                    GithubRepo(
                        name = "Test Repo 2",
                        description = "This is a test repo 2",
                        url = "https://github.com/testuser/testrepo2"
                    )
                )
            )
        }

    @Test
    fun githubViewModel_whenPopupDismissed_thenErrorTextIsEmpty() {
        viewModel.dismissPopup()
        assert(viewModel.repoState.value.error.isEmpty())
    }

}