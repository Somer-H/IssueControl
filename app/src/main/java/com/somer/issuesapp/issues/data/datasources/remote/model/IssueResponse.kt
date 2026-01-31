package com.somer.issuesapp.issues.data.datasources.remote.model

data class IssueResponse (
    val id: Long,
    val name: String,
    val status: String,
    val description: String,
    val timeToDo: String,
    val currentTime: String,
    val leftTime: String
)