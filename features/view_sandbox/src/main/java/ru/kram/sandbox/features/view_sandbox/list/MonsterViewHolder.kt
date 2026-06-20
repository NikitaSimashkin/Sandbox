package ru.kram.sandbox.features.view_sandbox.list

import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import ru.kram.sandbox.features.view_sandbox.R

class MonsterViewHolder(
    view: View,
    private val viewHolderNumber: Int,
): RecyclerView.ViewHolder(view) {

    private val icon = view.findViewById<ImageView>(R.id.icon)
    private val name = view.findViewById<TextView>(R.id.name)
    private val price = view.findViewById<TextView>(R.id.price)
    private val holderNumber = view.findViewById<TextView>(R.id.holder_number)
    private val positionNumber = view.findViewById<TextView>(R.id.position_number)

    fun bind(monster: MonsterData, position: Int) {
        icon.setImageResource(monster.icon)
        name.text = monster.name
        price.text = monster.price.toString()

        positionNumber.text = "Position: ${position}"
        holderNumber.text = "ViewHolder: ${viewHolderNumber}"
    }
}