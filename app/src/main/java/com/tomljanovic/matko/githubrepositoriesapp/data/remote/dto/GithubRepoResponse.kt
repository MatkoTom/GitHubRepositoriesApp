package com.tomljanovic.matko.githubrepositoriesapp.data.remote.dto

import com.google.gson.annotations.SerializedName

data class GithubRepoResponse(
    val id: Int,
    val name: String,
    val description: String? = null,
    @SerializedName(value = "html_url")
    val htmlUrl: String,
    val owner: Owner
)

data class Owner(
    @SerializedName(value = "avatar_url")
    val avatarUrl: String? = null
)