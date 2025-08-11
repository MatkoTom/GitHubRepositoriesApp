package com.tomljanovic.matko.githubrepositoriesapp.domain.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
import kotlinx.serialization.Serializable

@Serializable
@Parcelize
data class GithubRepo(
    val name: String,
    val description: String,
    val url: String = "",
    val avatarUrl: String = ""
) : Parcelable