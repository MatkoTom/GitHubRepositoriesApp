package com.tomljanovic.matko.githubrepositoriesapp.di

import android.app.Application
import androidx.room.Room
import com.tomljanovic.matko.githubrepositoriesapp.data.local.GithubRepoDatabase
import com.tomljanovic.matko.githubrepositoriesapp.data.remote.RepoService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.create
import javax.inject.Named
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Singleton
    @Provides
    fun provideInterceptor(): HttpLoggingInterceptor {
     return HttpLoggingInterceptor().setLevel(HttpLoggingInterceptor.Level.BODY)
    }

    @Singleton
    @Provides
    fun provideRetrofitClient(interceptor: HttpLoggingInterceptor): OkHttpClient {
        return OkHttpClient.Builder()
            .addInterceptor(interceptor)
            .build()
    }

    @Singleton
    @Provides
    fun provideRepoService(client: OkHttpClient): RepoService {
        return Retrofit.Builder().baseUrl(RepoService.BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build().create()
    }

    @Singleton
    @Provides
    fun provideGithubRepoDatabase(app: Application): GithubRepoDatabase {
        return Room.databaseBuilder(app, GithubRepoDatabase::class.java, "github_repo_db").build()
    }
}