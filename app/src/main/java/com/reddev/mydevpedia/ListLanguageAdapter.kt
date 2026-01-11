package com.reddev.mydevpedia

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions

class ListLanguageAdapter(private val listLanguage: ArrayList<Language>) : RecyclerView.Adapter<ListLanguageAdapter.ListViewHolder>() {

    private lateinit var onItemClickCallback: OnItemClickCallback

    fun setOnItemClickCallback(onItemClickCallback: OnItemClickCallback) {
        this.onItemClickCallback = onItemClickCallback
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ListViewHolder {
        val view: View = LayoutInflater.from(parent.context).inflate(R.layout.item_row_language, parent, false)
        return ListViewHolder(view)
    }

    override fun onBindViewHolder(holder: ListViewHolder, position: Int) {
        val language = listLanguage[position]
        Glide.with(holder.itemView.context)
            .load(language.logo)
            .apply(RequestOptions().override(55, 55))
            .into(holder.ivLogo)
        holder.tvName.text = language.name
        holder.tvCategory.text = language.category
        holder.cardView.setCardBackgroundColor(ContextCompat.getColor(holder.itemView.context, language.color))
        
        // Set transition name for the logo
        holder.ivLogo.transitionName = "logo_transition_${position}"

        holder.itemView.setOnClickListener { 
            onItemClickCallback.onItemClicked(listLanguage[holder.adapterPosition], holder.ivLogo)
        }
    }

    override fun getItemCount(): Int {
        return listLanguage.size
    }

    inner class ListViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var tvName: TextView = itemView.findViewById(R.id.tv_name)
        var tvCategory: TextView = itemView.findViewById(R.id.tv_category)
        var ivLogo: ImageView = itemView.findViewById(R.id.iv_logo)
        var cardView: CardView = itemView.findViewById(R.id.card_view)
    }

    interface OnItemClickCallback {
        fun onItemClicked(data: Language, logoView: View)
    }
}