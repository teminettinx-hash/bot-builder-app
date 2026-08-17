package com.botbuilder.app.ui.replies

import android.os.Bundle
import android.text.InputType
import android.widget.EditText
import android.widget.LinearLayout
import androidx.appcompat.app.AlertDialog
import androidx.recyclerview.widget.LinearLayoutManager
import com.botbuilder.app.R
import com.botbuilder.app.ui.BaseNavActivity
import com.botbuilder.app.ui.common.TwoLineItem
import com.botbuilder.app.ui.common.TwoLineListAdapter

class AutoRepliesActivity : BaseNavActivity() {

    override val screenTitle = "Auto Replies"
    override val showBackButton = true
    override val bottomNavTabId = R.id.nav_replies

    private val items = mutableListOf(
        TwoLineItem("Welcome Message", "Keywords: hi, hello, hey"),
        TwoLineItem("Pricing", "Keywords: price, cost, how much")
    )
    private lateinit var adapter: TwoLineListAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_list_screen)

        setupToolbar(findViewById(R.id.toolbar))
        setupBottomNav(findViewById(R.id.bottom_nav))

        val recycler = findViewById<androidx.recyclerview.widget.RecyclerView>(R.id.recycler_list)
        recycler.layoutManager = LinearLayoutManager(this)
        adapter = TwoLineListAdapter(items) { position ->
            items.removeAt(position)
            adapter.notifyItemRemoved(position)
            updateEmptyState()
        }
        recycler.adapter = adapter
        updateEmptyState()

        findViewById<com.google.android.material.floatingactionbutton.FloatingActionButton>(R.id.fab_add)
            .setOnClickListener { showAddDialog() }
    }

    private fun updateEmptyState() {
        findViewById<android.widget.TextView>(R.id.empty_state).visibility =
            if (items.isEmpty()) android.view.View.VISIBLE else android.view.View.GONE
    }

    private fun showAddDialog() {
        val padding = (16 * resources.displayMetrics.density).toInt()
        val container = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(padding, padding, padding, padding)
        }
        val labelInput = EditText(this).apply { hint = "Label (e.g. Pricing)" }
        val keywordsInput = EditText(this).apply { hint = "Keywords, separated by |" }
        val answerInput = EditText(this).apply {
            hint = "Bot's answer"
            inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_FLAG_MULTI_LINE
            minLines = 3
        }
        container.addView(labelInput)
        container.addView(keywordsInput)
        container.addView(answerInput)

        AlertDialog.Builder(this)
            .setTitle("Add Auto Reply")
            .setView(container)
            .setPositiveButton("Add") { _, _ ->
                val label = labelInput.text.toString().ifBlank { "Untitled" }
                val keywords = keywordsInput.text.toString().ifBlank { "—" }
                items.add(0, TwoLineItem(label, "Keywords: $keywords"))
                adapter.notifyItemInserted(0)
                updateEmptyState()
            }
            .setNegativeButton("Cancel", null)
            .show()
    }
}
