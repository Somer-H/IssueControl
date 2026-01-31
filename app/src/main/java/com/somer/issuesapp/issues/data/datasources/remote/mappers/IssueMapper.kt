package com.somer.issuesapp.issues.data.datasources.remote.mappers

import com.somer.issuesapp.issues.data.datasources.remote.model.IssueResponse
import com.somer.issuesapp.issues.domain.entities.Issue
import kotlin.time.Duration

fun IssueResponse.toDomain(): Issue {
    return Issue(
        id = this.id,
        name = this.name,
        status = this.status,
        description = this.description,
        timeToDo = Duration.parse(this.timeToDo),
        currentTime = Duration.parse(this.currentTime),
        leftTime = Duration.parse(this.leftTime)
    )
}