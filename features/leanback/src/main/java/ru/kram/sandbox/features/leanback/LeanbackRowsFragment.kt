package ru.kram.sandbox.features.leanback

import android.os.Bundle
import android.view.View
import androidx.leanback.app.RowsSupportFragment
import androidx.leanback.widget.ArrayObjectAdapter
import androidx.leanback.widget.DiffCallback
import androidx.leanback.widget.HeaderItem
import androidx.leanback.widget.HorizontalGridView
import androidx.leanback.widget.ListRow
import androidx.leanback.widget.ListRowPresenter

class LeanbackRowsFragment : RowsSupportFragment() {
    private val adapter = ArrayObjectAdapter(ListRowPresenter())
    private val listRowAdapter = ArrayObjectAdapter(ImagePresenterAdapter())
    private var itemCounter = 0
    private val items = mutableListOf<ImageItem>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        adapter.add(ListRow(HeaderItem(0, "Images"), listRowAdapter))
        setAdapter(adapter)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        verticalGridView?.post {
            println("Nikita ${verticalGridView?.findViewHolderForAdapterPosition(0)?.itemView?.javaClass?.simpleName}")
            (verticalGridView?.findViewById<HorizontalGridView>(androidx.leanback.R.id.row_content))?.apply {
                setOnScrollChangeListener { v, scrollX, scrollY, oldScrollX, oldScrollY ->
                    println("Nikita $selectedPosition")
                }
            }
        }
    }

    fun addItems(count: Int) {
        repeat(count) {
            items.add(ImageItem("https://picsum.photos/200/300?random=${itemCounter++}"))
        }
        updateAdapter(items)
    }

    fun clearItems() {
        itemCounter = 0
        items.clear()
        updateAdapter(emptyList())
    }

    private fun updateAdapter(items: List<ImageItem>) {
        (((getAdapter() as ArrayObjectAdapter).get(0) as ListRow).adapter as ArrayObjectAdapter).setItems(items, ImageDiffCallback())
    }

    private class ImageDiffCallback : DiffCallback<ImageItem>() {
        override fun areItemsTheSame(oldItem: ImageItem, newItem: ImageItem): Boolean {
            return oldItem.imageUrl == newItem.imageUrl
        }

        override fun areContentsTheSame(oldItem: ImageItem, newItem: ImageItem): Boolean {
            return oldItem.imageUrl == newItem.imageUrl
        }
    }
} 