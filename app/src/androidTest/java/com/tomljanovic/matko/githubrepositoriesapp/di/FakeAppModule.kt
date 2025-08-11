package com.tomljanovic.matko.githubrepositoriesapp.di

import android.app.Application
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.tomljanovic.matko.githubrepositoriesapp.data.local.GithubRepoDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.components.SingletonComponent
import dagger.hilt.testing.TestInstallIn
import javax.inject.Singleton

@Module
@TestInstallIn(
    components = [SingletonComponent::class],
    replaces = [AppModule::class]
)
object FakeAppModule {

    @Provides
    @Singleton
    fun provideFakeDatabase(app: Application): GithubRepoDatabase {
        return Room.databaseBuilder(
            context = app,
            klass = GithubRepoDatabase::class.java,
            name = "github_repo_db"
        ).build()
    }
}