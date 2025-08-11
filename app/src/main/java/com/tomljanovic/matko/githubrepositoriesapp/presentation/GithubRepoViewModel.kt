package com.tomljanovic.matko.githubrepositoriesapp.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tomljanovic.matko.githubrepositoriesapp.domain.repository.GithubRepository
import com.tomljanovic.matko.githubrepositoriesapp.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class GithubRepoViewModel @Inject constructor(
    private val repository: GithubRepository
) : ViewModel() {
    private val _repoState = MutableStateFlow(GithubRepoState())
    val repoState: StateFlow<GithubRepoState> = _repoState.asStateFlow()

    fun getGithubRepos(
        organization: String,
        fetchFromRemote: Boolean = false
    ) = viewModelScope.launch {
        repository.getGithubRepoList(
            organization = organization,
            isFromRemote = fetchFromRemote
        ).collect { result ->
            when (result) {
                is Resource.Success -> {
                    result.data?.let { repos ->
                        _repoState.update {
                            it.copy(
                                githubRepoList = repos
                            )
                        }
                    }
                }

                is Resource.Error -> {
                    result.message?.let {
                        _repoState.update {
                            it.copy(
                                error = result.message
                            )
                        }
                    }
                }

                is Resource.Loading -> {
                    _repoState.update {
                        it.copy(
                            isLoading = result.isLoading
                        )
                    }
                }
            }
        }
    }

    fun dismissPopup() {
        _repoState.update {
            it.copy(
                error = ""
            )
        }
    }
}