package com.somer.issuesapp.issues.domain.usecases

import com.somer.issuesapp.issues.domain.repositories.IssuesRepository

class DeleteIssueUseCase(private val repository: IssuesRepository) {
    suspend operator fun invoke(id: Long): Result<Unit> {
        return try {
            repository.deleteIssue(id)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}