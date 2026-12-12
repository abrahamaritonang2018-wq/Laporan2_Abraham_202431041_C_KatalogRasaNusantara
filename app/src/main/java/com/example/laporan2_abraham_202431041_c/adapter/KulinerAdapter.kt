package com.example.laporan2_abraham_202431041_c.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.laporan2_abraham_202431041_c.databinding.ItemKulinerBinding
import com.example.laporan2_abraham_202431041_c.model.KulinerItem

class KulinerAdapter (
    private val items: List<KulinerItem>,
    private val onItemClick: (KulinerItem) -> Unit
) : RecyclerView.Adapter<KulinerAdapter.KulinerViewHolder>() {

    inner class KulinerViewHolder(
        private val binding: ItemKulinerBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: KulinerItem) {
            binding.ivItemGambar.setImageResource(item.gambarResId)
            binding.tvItemNama.text = item.nama
            binding.tvItemDeskripsiSingkat.text = item.deskripsiSingkat

            binding.root.setOnClickListener {
                onItemClick(item)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): KulinerViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = ItemKulinerBinding.inflate(inflater, parent, false)
        return KulinerViewHolder(binding)
    }

    override fun onBindViewHolder(holder: KulinerViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size
}