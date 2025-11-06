package com.example.homework1

import android.view.View
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class SquareViewHolder (view: View) : RecyclerView.ViewHolder(view) {
    private val view1 = view.findViewById<TextView>(R.id.text_1)

    fun bind(item: Square) {
        view1.text = item.text1
    }
}