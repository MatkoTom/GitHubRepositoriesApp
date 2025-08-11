package com.tomljanovic.matko.githubrepositoriesapp.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [GithubRepoEntity::class],
    version = 1,
    exportSchema = false
)
abstract class GithubRepoDatabase: RoomDatabase() {
    abstract val dao: GithubRepoDao
}