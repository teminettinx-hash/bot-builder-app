package com.botbuilder.app.ui.commands

import android.os.Bundle
import android.widget.EditText
import android.widget.LinearLayout
import androidx.appcompat.app.AlertDialog
import androidx.recyclerview.widget.LinearLayoutManager
import com.botbuilder.app.R
import com.botbuilder.app.ui.BaseNavActivity
import com.botbuilder.app.ui.common.TwoLineItem
import com.botbuilder.app.ui.common.TwoLineListAdapter

class BotCommandsActivity : BaseNavActivity() {

    override val screenTitle = "Bot Commands"
    override val showBackButton = true
    override val bottomNavTabId = R.id.nav_replies

    private val items = mutableListOf(
        TwoLineItem("/price", "Check our latest pricing", R.drawable.ic_payments),
        TwoLineItem("/hours", "View business hours", R.drawable.ic_schedule),
        TwoLineItem("/support", "Contact a human agent", R.drawable.ic_help)
    )
    private lateinit var adapter: TwoLineListAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bot_commands)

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
        val commandInput = EditText(this).apply { hint = "Command Name (e.g. price)" }
        val descriptionInput = EditText(this).apply { hint = "Description" }
        val answerInput = EditText(this).apply { hint = "Bot Answer" }
        container.addView(commandInput)
        container.addView(descriptionInput)
        container.addView(answerInput)

        AlertDialog.Builder(this)
            .setTitle("Add Command")
            .setView(container)
            .setPositiveButton("Add") { _, _ ->
                val command = commandInput.text.toString().trim().removePrefix("/").ifBlank { "command" }
                val description = descriptionInput.text.toString().ifBlank { "No description" }
                items.add(0, TwoLineItem("/$command", description, R.drawable.ic_code))
                adapter.notifyItemInserted(0)
                updateEmptyState()
            }
            .setNegativeButton("Cancel", null)
            .show()
    }
}
