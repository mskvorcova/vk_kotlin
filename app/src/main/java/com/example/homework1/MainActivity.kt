package com.example.homework1

import android.content.res.Configuration
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    lateinit var recyclerView: RecyclerView
    private lateinit var adapter: SquareAdapter
    private lateinit var addButton: Button
    private val squares = ArrayList<Square>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recycler_view)
        recyclerView.layoutManager = GridLayoutManager(this, getSpanCount())
        addButton = findViewById(R.id.addButton)

        if (savedInstanceState != null) {
            val count = savedInstanceState.getInt("count", 0)
            repeat(count) { i -> squares.add(Square((i + 1).toString())) }
        } else {
            repeat(9) { i -> squares.add(Square((i + 1).toString())) }
        }

        adapter = SquareAdapter(squares)
        recyclerView.adapter = adapter

        addButton.setOnClickListener {
            val nextIndex = squares.size + 1
            adapter.addItem(Square(nextIndex.toString()))
        }
    }

    private fun getSpanCount(): Int {
        return if (resources.configuration.orientation == Configuration.ORIENTATION_PORTRAIT) 3 else 4
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt("count", squares.size)
    }

    override fun onConfigurationChanged(newConfig: Configuration) {
        super.onConfigurationChanged(newConfig)
        (recyclerView.layoutManager as GridLayoutManager).spanCount = getSpanCount()
    }
}