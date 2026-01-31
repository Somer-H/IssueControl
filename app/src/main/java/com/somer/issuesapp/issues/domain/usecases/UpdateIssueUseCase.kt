package com.somer.issuesapp.issues.domain.usecases

import com.somer.issuesapp.issues.domain.entities.Issue
import com.somer.issuesapp.issues.domain.repositories.IssuesRepository
import kotlin.time.Duration

class UpdateIssueUseCase(private val repository: IssuesRepository) {
    suspend operator fun invoke(id: Long, name: String, description: String, status: String, timeToDo: Duration, currentTime: Duration): Result<Issue> {
        return try {
            val issue = repository.updateIssue(id, name, description, status, timeToDo, currentTime)
            Result.success(issue)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}