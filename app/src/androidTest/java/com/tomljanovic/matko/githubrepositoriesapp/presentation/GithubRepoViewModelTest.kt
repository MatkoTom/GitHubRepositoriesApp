package com.tomljanovic.matko.githubrepositoriesapp.presentation

import androidx.compose.ui.test.junit4.createAndroidComposeRule
import com.tomljanovic.matko.githubrepositoriesapp.MainActivity
import com.tomljanovic.matko.githubrepositoriesapp.domain.model.GithubRepo
import com.tomljanovic.matko.githubrepositoriesapp.repository.FakeGithubRepositoryImpl
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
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
import org.junit.Rule
import org.junit.Test
import javax.inject.Inject

@HiltAndroidTest
class GithubRepoViewModelTest {
    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @get:Rule
    val hiltRule = HiltAndroidRule(this)

    private lateinit var viewModel: GithubRepoViewModel

    private val testScheduler = TestCoroutineScheduler()
    private val testDispatcher = StandardTestDispatcher(testScheduler)

    @Inject
    lateinit var repository: FakeGithubRepositoryImpl

    @OptIn(ExperimentalCoroutinesApi::class)
    @Before
    fun setUp() {
        hiltRule.inject()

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
            assert(viewModel.repoState.value.githubRepoList.contains(
                GithubRepo(
                    name = "Test Repo 2",
                    description = "This is a test repo 2",
                    url = "https://github.com/testuser/testrepo2"
                )
            ))
        }

}