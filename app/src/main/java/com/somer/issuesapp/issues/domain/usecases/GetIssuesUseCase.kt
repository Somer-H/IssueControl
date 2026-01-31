package com.somer.issuesapp.issues.domain.usecases

import com.somer.issuesapp.issues.domain.entities.Issue
import com.somer.issuesapp.issues.domain.repositories.IssuesRepository

class GetIssuesUseCase(private val repository: IssuesRepository) {
    suspend operator fun invoke(): Result<List<Issue>> {
        return try {
            val issues = repository.getIssues()
            Result.success(issues)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}