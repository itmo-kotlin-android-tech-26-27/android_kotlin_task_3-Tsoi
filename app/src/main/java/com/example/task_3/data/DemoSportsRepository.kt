package com.example.task_3.data

import com.example.task_3.BuildConfig
import com.example.task_3.domain.SportsRepository
import com.example.task_3.domain.SportsSection
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DemoSportsRepository @Inject constructor() : SportsRepository {
    private val sections = when (BuildConfig.DEMO_DATA_SET) {
        EMPTY_SECTIONS -> emptyList()
        EMPTY_GROUPS -> listOf(demoSections().first().copy(groups = emptyList()))
        else -> demoSections()
    }

    init {
        require(sections.map { it.id }.distinct().size == sections.size) {
            "Section ids must be unique"
        }
    }

    override fun getSections(): List<SportsSection> = sections

    private companion object {
        const val EMPTY_SECTIONS = "empty_sections"
        const val EMPTY_GROUPS = "empty_groups"
    }
}
