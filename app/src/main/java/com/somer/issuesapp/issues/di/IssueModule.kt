package com.somer.issuesapp.issues.di

import com.somer.issuesapp.core.di.AppContainer
import com.somer.issuesapp.issues.domain.usecases.CreateIssueUseCase
import com.somer.issuesapp.issues.domain.usecases.DeleteIssueUseCase
import com.somer.issuesapp.issues.domain.usecases.GetIssuesUseCase
import com.somer.issuesapp.issues.domain.usecases.UpdateCurrentTimeUseCase
import com.somer.issuesapp.issues.domain.usecases.UpdateIssueUseCase
import com.somer.issuesapp.issues.presentation.viewmodels.IssuesViewModelFactory

class IssueModule(
    private val appContainer: AppContainer
) {
    private val issueRepository = appContainer.issuesRepository

    private fun provideGetIssuesUseCase(): GetIssuesUseCase {
        return GetIssuesUseCase(issueRepository)
    }

    private fun provideCreateIssueUseCase(): CreateIssueUseCase {
        return CreateIssueUseCase(issueRepository)
    }

    private fun provideUpdateIssueUseCase(): UpdateIssueUseCase {
        return UpdateIssueUseCase(issueRepository)
    }

    private fun provideUpdateCurrentTimeUseCase(): UpdateCurrentTimeUseCase {
        return UpdateCurrentTimeUseCase(issueRepository)
    }

    private fun provideDeleteIssueUseCase(): DeleteIssueUseCase {
        return DeleteIssueUseCase(issueRepository)
    }

    fun provideIssuesViewModelFactory(): IssuesViewModelFactory {
        return IssuesViewModelFactory(
            getIssuesUseCase = provideGetIssuesUseCase(),
            createIssueUseCase = provideCreateIssueUseCase(),
            updateIssueUseCase = provideUpdateIssueUseCase(),
            updateCurrentTimeUseCase = provideUpdateCurrentTimeUseCase(),
            deleteIssueUseCase = provideDeleteIssueUseCase()
        )
    }
}