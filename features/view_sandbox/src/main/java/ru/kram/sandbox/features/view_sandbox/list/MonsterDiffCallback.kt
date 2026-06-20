package ru.kram.sandbox.features.view_sandbox.list

import androidx.recyclerview.widget.DiffUtil

class MonsterDiffCallback : DiffUtil.ItemCallback<MonsterData>() {
    override fun areItemsTheSame(oldItem: MonsterData, newItem: MonsterData): Boolean = oldItem == newItem
    override fun areContentsTheSame(oldItem: MonsterData, newItem: MonsterData): Boolean = oldItem == newItem
}