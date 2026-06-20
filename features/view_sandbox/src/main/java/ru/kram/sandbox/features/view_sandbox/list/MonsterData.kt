package ru.kram.sandbox.features.view_sandbox.list

import androidx.annotation.DrawableRes

data class MonsterData(
    @param:DrawableRes val icon: Int,
    val name: String,
    val price: Int
)