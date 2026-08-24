package com.botbuilder.app.ui.common

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.botbuilder.app.R

data class TwoLineItem(val title: String, val subtitle: String, val iconRes: Int? = null)

/**
 * Minimal RecyclerView adapter shared by Auto Replies, Bot Commands, and File
 * Links. Holds data in memory only — nothing is persisted yet, that comes
 * with the core app logic.
 */
class TwoLineListAdapter(
    private val items: MutableList<TwoLineItem>,
    private val onDelete: (Int) -> Unit
) : RecyclerView.Adapter<TwoLineListAdapter.ViewHolder>() {

    class ViewHolder(view: android.view.View) : RecyclerView.ViewHolder(view) {
        val icon: android.widget.ImageView = view.findViewById(R.id.item_icon)
        val title: android.widget.TextView = view.findViewById(R.id.item_title)
        val subtitle: android.widget.TextView = view.findViewById(R.id.item_subtitle)
        val delete: android.widget.ImageButton = view.findViewById(R.id.item_delete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_list_two_line, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]
        holder.title.text = item.title
        holder.subtitle.text = item.subtitle
        if (item.iconRes != null) {
            holder.icon.setImageResource(item.iconRes)
            holder.icon.visibility = View.VISIBLE
        } else {
            holder.icon.visibility = View.GONE
        }
        holder.delete.setOnClickListener { onDelete(holder.adapterPosition) }
    }

    override fun getItemCount(): Int = items.size
}
