package ru.kram.sandbox.features.view_sandbox.list

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import ru.kram.sandbox.features.view_sandbox.R

class MonsterFragment: Fragment() {

    private var monsterList: RecyclerView? = null

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        return inflater.inflate(R.layout.fragment_monster, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        monsterList = view.findViewById(R.id.monster_list)
        monsterList?.layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL, false)
        val adapter = MonsterAdapter()
        monsterList?.adapter = adapter
        adapter.submitList(getMonsterListData())
    }

    override fun onDestroyView() {
        super.onDestroyView()
        monsterList = null
    }

    private fun getMonsterListData() = buildList {
        repeat(100) {
            add(
                MonsterData(
                    icon = R.drawable.shrek,
                    name = "Shrek",
                    price = 1000,
                )
            )
        }
    }
}