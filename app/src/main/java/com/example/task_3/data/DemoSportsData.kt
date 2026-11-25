package com.example.task_3.data

import com.example.task_3.domain.SportsGroup
import com.example.task_3.domain.SportsSection

internal fun demoSections(): List<SportsSection> = listOf(
    SportsSection(
        id = "boxing-center",
        name = "Бокс",
        location = "Центр · Лиговский проспект, 50",
        groups = listOf(
            SportsGroup("initial", "Начальная", athleteCount = 18, trainingCount = 12, attendedVisits = 177),
            SportsGroup("juniors", "Юниоры", athleteCount = 16, trainingCount = 12, attendedVisits = 121),
            SportsGroup("senior", "Старшая", athleteCount = 20, trainingCount = 12, attendedVisits = 218),
            SportsGroup("adult", "Взрослая", athleteCount = 14, trainingCount = 12, attendedVisits = 131),
        ),
    ),
    SportsSection(
        id = "judo-north",
        name = "Дзюдо",
        location = "Север · проспект Просвещения, 32",
        groups = listOf(
            SportsGroup("children", "Детская", athleteCount = 15, trainingCount = 12, attendedVisits = 153),
            SportsGroup("juniors", "Юниоры", athleteCount = 12, trainingCount = 12, attendedVisits = 120),
            SportsGroup("adult", "Взрослая", athleteCount = 10, trainingCount = 12, attendedVisits = 96),
        ),
    ),
    SportsSection(
        id = "swimming-south",
        name = "Плавание",
        location = "Юг · Московский проспект, 120",
        groups = listOf(
            SportsGroup("initial", "Начальная", athleteCount = 14, trainingCount = 12, attendedVisits = 134),
            SportsGroup("adult", "Взрослая", athleteCount = 12, trainingCount = 12, attendedVisits = 118),
            SportsGroup("new-group", "Оздоровительная", athleteCount = 8, trainingCount = 0, attendedVisits = 0),
        ),
    ),
)
