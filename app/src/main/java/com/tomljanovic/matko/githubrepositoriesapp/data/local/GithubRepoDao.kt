package com.tomljanovic.matko.githubrepositoriesapp.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface GithubRepoDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRepo(repo: GithubRepoEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRepos(repos: List<GithubRepoEntity>)

    @Query("SELECT * FROM githubrepoentity ORDER BY id DESC")
    suspend fun getLocalRepos(): List<GithubRepoEntity>
}