package com.tomljanovic.matko.githubrepositoriesapp.di

import com.tomljanovic.matko.githubrepositoriesapp.data.repository.GithubRepositoryImpl
import com.tomljanovic.matko.githubrepositoriesapp.domain.repository.GithubRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun provideGithubRepository(githubRepositoryImpl: GithubRepositoryImpl): GithubRepository
}