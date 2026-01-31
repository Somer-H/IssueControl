package com.somer.issuesapp.core.network

import com.somer.issuesapp.issues.data.datasources.remote.model.IssueRequest
import com.somer.issuesapp.issues.data.datasources.remote.model.IssueResponse
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

interface IssuesApi {
    @GET("issues")
    suspend fun getIssues(): List<IssueResponse>

    @POST("issues")
    suspend fun createIssue(@Body issue: IssueRequest): IssueResponse

    @PUT("issues/{id}")
    suspend fun updateIssue(@Path("id") id: Long, @Body issue: IssueRequest): IssueResponse

    @PATCH("issues/{id}")
    suspend fun updateCurrentTime(@Path("id") id: Long, @Query("currentTime") currentTime: String): IssueResponse

    @DELETE("issues/{id}")
    suspend fun deleteIssue(@Path("id") id: Long)
}