package com.somer.issuesapp.issues.domain.usecases

import com.somer.issuesapp.issues.domain.entities.Issue
import com.somer.issuesapp.issues.domain.repositories.IssuesRepository
import kotlin.time.Duration

class CreateIssueUseCase(private val repository: IssuesRepository) {
    suspend operator fun invoke(name: String, description: String, status: String, timeToDo: Duration): Result<Issue> {
        return try {
            val issue = repository.createIssue(name, description, status, timeToDo)
            Result.success(issue)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}