package com.botbuilder.app.ui.files

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.LinearLayout
import androidx.appcompat.app.AlertDialog
import androidx.recyclerview.widget.LinearLayoutManager
import com.botbuilder.app.R
import com.botbuilder.app.ui.BaseNavActivity
import com.botbuilder.app.ui.common.TwoLineItem
import com.botbuilder.app.ui.common.TwoLineListAdapter

class FileLinksActivity : BaseNavActivity() {

    override val screenTitle = "File Links"
    override val showBackButton = true
    // No bottom nav on this screen — matches the original "canvas" style
    // sub-screen (reached only via the back arrow), same as Broadcast.

    private val items = mutableListOf(
        TwoLineItem("Product Catalog", "Full list of 2024 items with pricing — catalog_v2_final.pdf", R.drawable.ic_description),
        TwoLineItem("Setup Guide", "Step-by-step onboarding for new clients — onboarding-docs.google.com/...", R.drawable.ic_description)
    )
    private lateinit var adapter: TwoLineListAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_list_screen)

        setupToolbar(findViewById(R.id.toolbar))
        findViewById<View>(R.id.bottom_nav).visibility = View.GONE

        findViewById<android.widget.TextView>(R.id.list_subtitle).apply {
            text = "Manage and share direct access to your documentation and assets."
            visibility = View.VISIBLE
        }
        findViewById<android.widget.TextView>(R.id.empty_state).text = "No links yet"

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
            if (items.isEmpty()) View.VISIBLE else View.GONE
    }

    private fun showAddDialog() {
        val padding = (16 * resources.displayMetrics.density).toInt()
        val container = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(padding, padding, padding, padding)
        }
        val labelInput = EditText(this).apply { hint = "Link Name" }
        val urlInput = EditText(this).apply { hint = "File URL" }
        val captionInput = EditText(this).apply { hint = "Caption" }
        container.addView(labelInput)
        container.addView(urlInput)
        container.addView(captionInput)

        AlertDialog.Builder(this)
            .setTitle("Add New Link")
            .setView(container)
            .setPositiveButton("Add") { _, _ ->
                val label = labelInput.text.toString().ifBlank { "Untitled" }
                val url = urlInput.text.toString().ifBlank { "No URL set" }
                items.add(0, TwoLineItem(label, url, R.drawable.ic_description))
                adapter.notifyItemInserted(0)
                updateEmptyState()
            }
            .setNegativeButton("Cancel", null)
            .show()
    }
}
