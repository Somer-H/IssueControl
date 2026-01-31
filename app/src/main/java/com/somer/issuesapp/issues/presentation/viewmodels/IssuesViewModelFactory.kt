package com.somer.issuesapp.issues.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.somer.issuesapp.issues.domain.usecases.CreateIssueUseCase
import com.somer.issuesapp.issues.domain.usecases.DeleteIssueUseCase
import com.somer.issuesapp.issues.domain.usecases.GetIssuesUseCase
import com.somer.issuesapp.issues.domain.usecases.UpdateCurrentTimeUseCase
import com.somer.issuesapp.issues.domain.usecases.UpdateIssueUseCase

class IssuesViewModelFactory(
    private val getIssuesUseCase: GetIssuesUseCase,
    private val createIssueUseCase: CreateIssueUseCase,
    private val updateIssueUseCase: UpdateIssueUseCase,
    private val updateCurrentTimeUseCase: UpdateCurrentTimeUseCase,
    private val deleteIssueUseCase: DeleteIssueUseCase
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(IssuesViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return IssuesViewModel(
                getIssuesUseCase = getIssuesUseCase,
                createIssueUseCase = createIssueUseCase,
                updateIssueUseCase = updateIssueUseCase,
                updateCurrentTimeUseCase = updateCurrentTimeUseCase,
                deleteIssueUseCase = deleteIssueUseCase
            ) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}