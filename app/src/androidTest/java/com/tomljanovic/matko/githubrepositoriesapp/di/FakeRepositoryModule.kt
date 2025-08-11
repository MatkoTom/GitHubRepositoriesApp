package com.tomljanovic.matko.githubrepositoriesapp.di

import com.tomljanovic.matko.githubrepositoriesapp.domain.repository.GithubRepository
import com.tomljanovic.matko.githubrepositoriesapp.repository.FakeGithubRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.components.SingletonComponent
import dagger.hilt.testing.TestInstallIn
import javax.inject.Singleton

@Module
@TestInstallIn(
    components = [SingletonComponent::class],
    replaces = [RepositoryModule::class]
)
abstract class FakeRepositoryModule {

    @Singleton
    @Binds
    abstract fun provideFakeGithubRepository(fakeGithubRepositoryImpl: FakeGithubRepositoryImpl): GithubRepository
}