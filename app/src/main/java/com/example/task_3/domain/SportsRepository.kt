package com.example.task_3.domain

interface SportsRepository {
    fun getSections(): List<SportsSection>

    fun getSection(id: String): SportsSection? =
        getSections().firstOrNull { it.id == id }

    fun getGroup(sectionId: String, groupId: String): SportsGroup? =
        getSection(sectionId)?.groups?.firstOrNull { it.id == groupId }
}
