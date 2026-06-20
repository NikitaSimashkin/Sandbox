package ru.kram.sandbox.features.view_sandbox.list

import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import ru.kram.sandbox.features.view_sandbox.R

class MonsterAdapter: ListAdapter<MonsterData, MonsterViewHolder>(MonsterDiffCallback()) {

    private var viewHolderCounter = 0

    override fun onBindViewHolder(holder: MonsterViewHolder, position: Int) {
        holder.bind(monster = getItem(position), position = position)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MonsterViewHolder {
        return MonsterViewHolder(
            view = View.inflate(parent.context, R.layout.monster_item, null),
            viewHolderNumber = viewHolderCounter++,
        )
    }
}