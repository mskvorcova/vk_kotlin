package com.example.homework1

import android.content.res.Configuration
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.cardview.widget.CardView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView

class SquareAdapter(
    val squares : ArrayList<Square>
) : RecyclerView.Adapter<SquareViewHolder>() {

    companion object {
        const val PORTRAIT_COLUMNS = 3
        const val LANDSCAPE_COLUMNS = 4

        const val SQUARE_SIZE = 16
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): SquareViewHolder {
        return SquareViewHolder(
            LayoutInflater.from(parent.context)
                .inflate(R.layout.square, parent, false))
    }

    override fun onBindViewHolder(
        holder: SquareViewHolder,
        position: Int
    ) {
        val square = squares[position]
        holder.bind(square)
        val displayMetrics = holder.itemView.context.resources.displayMetrics
        val screenWidth = displayMetrics.widthPixels

        val spanCount = if (holder.itemView.context.resources.configuration.orientation
            == Configuration.ORIENTATION_PORTRAIT) PORTRAIT_COLUMNS else LANDSCAPE_COLUMNS

        val spacing = (spanCount + 1) * SQUARE_SIZE * displayMetrics.density
        val size = ((screenWidth - spacing) / spanCount).toInt()

        val layoutParams = holder.itemView.layoutParams
        layoutParams.width = size
        layoutParams.height = size
        holder.itemView.layoutParams = layoutParams
        val color = if (position % 2 == 0)
            ContextCompat.getColor(holder.itemView.context, R.color.red)
        else
            ContextCompat.getColor(holder.itemView.context, R.color.blue)

        (holder.itemView as CardView).setCardBackgroundColor(color)
    }

    override fun getItemCount(): Int {
        return squares.size
    }

    fun addItem(square: Square) {
        squares.add(square)
        notifyItemInserted(squares.size - 1)
    }

}