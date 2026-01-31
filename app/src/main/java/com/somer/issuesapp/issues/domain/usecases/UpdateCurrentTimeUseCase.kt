package com.somer.issuesapp.issues.domain.usecases

import com.somer.issuesapp.issues.domain.entities.Issue
import com.somer.issuesapp.issues.domain.repositories.IssuesRepository
import kotlin.time.Duration

class UpdateCurrentTimeUseCase(private val repository: IssuesRepository) {
    suspend operator fun invoke(id: Long, currentTime: Duration): Result<Issue> {
        return try {
            val issue = repository.updateCurrentTime(id, currentTime)
            Result.success(issue)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}