package com.somer.issuesapp.issues.data.repositories

import com.somer.issuesapp.core.network.IssuesApi
import com.somer.issuesapp.issues.data.datasources.remote.mappers.toDomain
import com.somer.issuesapp.issues.data.datasources.remote.model.IssueRequest
import com.somer.issuesapp.issues.domain.entities.Issue
import com.somer.issuesapp.issues.domain.repositories.IssuesRepository
import kotlin.time.Duration

class IssuesRepositoryImpl(
    private val issuesApi: IssuesApi
) : IssuesRepository {
    override suspend fun getIssues(): List<Issue> {
        return issuesApi.getIssues().map { it.toDomain() }
    }

    override suspend fun createIssue(
        name: String,
        description: String,
        status: String,
        timeToDo: Duration
    ): Issue {
        val request = IssueRequest(
            name = name,
            status = status,
            description = description,
            timeToDo = timeToDo.toIsoString(),
            currentTime = Duration.ZERO.toIsoString()
        )
        return issuesApi.createIssue(request).toDomain()
    }

    override suspend fun updateIssue(
        id: Long,
        name: String,
        description: String,
        status: String,
        timeToDo: Duration,
        currentTime: Duration
    ): Issue {
        val request = IssueRequest(
            name = name,
            status = status,
            description = description,
            timeToDo = timeToDo.toIsoString(),
            currentTime = currentTime.toIsoString()
        )
        return issuesApi.updateIssue(id, request).toDomain()
    }

    override suspend fun updateCurrentTime(id: Long, currentTime: Duration): Issue {
        return issuesApi.updateCurrentTime(id, currentTime.toIsoString()).toDomain()
    }

    override suspend fun deleteIssue(id: Long) {
        issuesApi.deleteIssue(id)
    }
}