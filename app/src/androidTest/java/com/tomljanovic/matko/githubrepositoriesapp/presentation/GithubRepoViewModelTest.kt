package com.tomljanovic.matko.githubrepositoriesapp.presentation

import androidx.compose.ui.test.junit4.createAndroidComposeRule
import com.tomljanovic.matko.githubrepositoriesapp.MainActivity
import com.tomljanovic.matko.githubrepositoriesapp.repository.FakeGithubRepositoryImpl
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestCoroutineScheduler
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Rule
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

    // Add instrumented tests below

}