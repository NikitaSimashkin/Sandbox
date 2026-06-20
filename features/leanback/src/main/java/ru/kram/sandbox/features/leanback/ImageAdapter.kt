package ru.kram.sandbox.features.leanback

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.leanback.widget.ArrayObjectAdapter
import androidx.leanback.widget.Presenter
import coil.load

data class ImageItem(val imageUrl: String)

class ImageViewHolder(view: View) : Presenter.ViewHolder(view) {
    private val imageView: ImageView = view.findViewById(R.id.imageView)

    fun bind(imageUrl: String) {
        imageView.load(imageUrl) {
            crossfade(true)
            placeholder(R.drawable.doklad)
        }
    }
}

class ImagePresenterAdapter : Presenter() {
    override fun onCreateViewHolder(parent: ViewGroup): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_image, parent, false)
        return ImageViewHolder(view)
    }

    override fun onBindViewHolder(viewHolder: ViewHolder, item: Any?) {
        val imageItem = item as? ImageItem ?: return
        (viewHolder as? ImageViewHolder)?.bind(imageItem.imageUrl)
    }

    override fun onUnbindViewHolder(viewHolder: ViewHolder) = Unit
} 