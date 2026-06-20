package ru.kram.sandbox.features.view_sandbox

import android.content.Context
import android.util.AttributeSet
import android.view.ViewGroup
import androidx.core.view.isGone

class StackLayout @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
    defStyleRes: Int = 0,
): ViewGroup(context, attrs, defStyleAttr, defStyleRes) {

    override fun onMeasure(widthMeasureSpec: Int, heightMeasureSpec: Int) {
        var leftStackWidth = 0
        var rightStackWidth = 0
        var maxHeight = 0

        for (i in 0 until childCount) {
            val child = getChildAt(i)
            if (child.isGone) continue

            measureChildWithMargins(
                child,
                widthMeasureSpec,
                0,
                heightMeasureSpec,
                0,
            )
            val lp = child.layoutParams as LayoutParams
            when (lp.position) {
                LayoutParams.POSITION_LEFT -> leftStackWidth += child.measuredWidth
                LayoutParams.POSITION_RIGHT -> rightStackWidth += child.measuredWidth
            }
            maxHeight = maxOf(maxHeight, child.measuredHeight)
        }

        setMeasuredDimension(
            resolveSize(leftStackWidth + rightStackWidth, widthMeasureSpec),
            resolveSize(maxHeight, heightMeasureSpec)
        )
    }

    override fun onLayout(changed: Boolean, l: Int, t: Int, r: Int, b: Int) {
        val width = r - l
        var currentLeft = paddingLeft
        var currentRight = width - paddingRight
        val top = paddingTop

        for (i in 0 until childCount) {
            val child = getChildAt(i)
            if (child.isGone) continue

            val lp = child.layoutParams as LayoutParams

            val childLeft: Int
            val childRight: Int
            when(lp.position) {
                LayoutParams.POSITION_LEFT -> {
                    childLeft = currentLeft
                    childRight = currentLeft + child.measuredWidth
                    currentLeft += child.measuredWidth
                }
                LayoutParams.POSITION_RIGHT -> {
                    childRight = currentRight
                    childLeft = currentRight - child.measuredWidth
                    currentRight -= child.measuredWidth
                }
                else -> {
                    childLeft = 0
                    childRight = 0
                }
            }

            child.layout(childLeft, top, childRight, child.measuredHeight)
        }
    }

    override fun generateLayoutParams(attrs: AttributeSet): LayoutParams {
        return LayoutParams(context, attrs)
    }

    override fun generateLayoutParams(p: ViewGroup.LayoutParams): ViewGroup.LayoutParams {
        return LayoutParams(p)
    }

    override fun generateDefaultLayoutParams(): ViewGroup.LayoutParams {
        return LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT)
    }

    override fun checkLayoutParams(p: ViewGroup.LayoutParams): Boolean {
        return p is LayoutParams
    }

    class LayoutParams : ViewGroup.MarginLayoutParams {
        var position: Int = POSITION_LEFT

        constructor(context: Context, attrs: AttributeSet) : super(context, attrs) {
            val typedArray = context.obtainStyledAttributes(attrs, R.styleable.StackLayout)
            position = typedArray.getInt(R.styleable.StackLayout_layout_position, POSITION_LEFT)
            typedArray.recycle()
        }

        constructor(width: Int, height: Int) : super(width, height)
        constructor(source: ViewGroup.LayoutParams) : super(source)

        companion object {
            const val POSITION_LEFT = 0
            const val POSITION_RIGHT = 1
        }
    }
}