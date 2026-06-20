package ru.kram.sandbox.features.leanback

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import ru.kram.sandbox.features.leanback.databinding.FragmentLeanbackBinding
import java.util.PriorityQueue

class LeanbackFragment : Fragment() {
    private var _binding: FragmentLeanbackBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentLeanbackBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupButtons()
        setupRowsFragment()
        val list = PriorityQueue<Int>()
        list.remove()
    }

    private fun setupButtons() {
        binding.addButton.setOnClickListener {
            addItems()
        }

        binding.clearButton.setOnClickListener {
            clearItems()
        }
    }

    private fun setupRowsFragment() {
        childFragmentManager.beginTransaction()
            .replace(R.id.rowsFragmentContainer, LeanbackRowsFragment())
            .commit()
    }

    private fun addItems() {
        val rowsFragment = childFragmentManager.findFragmentById(R.id.rowsFragmentContainer) as? LeanbackRowsFragment
        rowsFragment?.addItems(10)
    }

    private fun clearItems() {
        val rowsFragment = childFragmentManager.findFragmentById(R.id.rowsFragmentContainer) as? LeanbackRowsFragment
        rowsFragment?.clearItems()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}