package com.somer.issuesapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.somer.issuesapp.core.di.AppContainer
import com.somer.issuesapp.issues.di.IssueModule
import com.somer.issuesapp.issues.presentation.screens.IssuesScreen
import com.somer.issuesapp.ui.theme.IssuesAppTheme

class MainActivity : ComponentActivity() {
    private lateinit var appContainer: AppContainer

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        appContainer = AppContainer()
        val issueModule = IssueModule(appContainer)
        enableEdgeToEdge()
        setContent {
            IssuesAppTheme {
                IssuesScreen(factory = issueModule.provideIssuesViewModelFactory())
            }
        }
    }
}