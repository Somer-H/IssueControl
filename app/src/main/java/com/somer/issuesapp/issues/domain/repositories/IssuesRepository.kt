package com.somer.issuesapp.issues.domain.repositories

import com.somer.issuesapp.issues.domain.entities.Issue
import kotlin.time.Duration

interface IssuesRepository {
    suspend fun getIssues(): List<Issue>
    suspend fun createIssue(name: String, description: String, status: String, timeToDo: Duration): Issue
    suspend fun updateIssue(id: Long, name: String, description: String, status: String, timeToDo: Duration, currentTime: Duration): Issue
    suspend fun updateCurrentTime(id: Long, currentTime: Duration): Issue
    suspend fun deleteIssue(id: Long)
}