package com.tomljanovic.matko.githubrepositoriesapp.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class GithubRepoEntity(
    @PrimaryKey
    val id: Int,
    val name: String,
    val description: String,
    val url: String,
    val avatarUrl: String
)