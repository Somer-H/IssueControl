package com.somer.issuesapp.core.di

import com.somer.issuesapp.core.network.IssuesApi
import com.somer.issuesapp.issues.data.repositories.IssuesRepositoryImpl
import com.somer.issuesapp.issues.domain.repositories.IssuesRepository
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class AppContainer {
    private val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl("http://10.0.2.2:8080/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    private val issuesApi: IssuesApi by lazy {
        retrofit.create(IssuesApi::class.java)
    }

    val issuesRepository: IssuesRepository by lazy {
        IssuesRepositoryImpl(issuesApi)
    }
}