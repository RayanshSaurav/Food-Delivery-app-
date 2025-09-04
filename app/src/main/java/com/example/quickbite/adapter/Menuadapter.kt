package com.example.quickbite.adapter

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View.OnClickListener
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.quickbite.DetailsActivity
import com.example.quickbite.databinding.MemuItemBinding

class Menuadapter(private val menuItemsName: List<String>, private val menuItemPrice: List<String>, private val MenuImage: List<Int>, private val requireContext: Context): RecyclerView.Adapter<Menuadapter.menuviewholder>() {

    private val itemClickListener:OnClickListener ?=null

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): menuviewholder {
        val binding=MemuItemBinding.inflate(LayoutInflater.from(parent.context),parent,false)
        return menuviewholder(binding)
    }

    override fun onBindViewHolder(holder: menuviewholder, position: Int) {
        holder.bind(position)
    }
    override fun getItemCount(): Int =menuItemsName.size
    inner class menuviewholder (private val binding:MemuItemBinding):RecyclerView.ViewHolder(binding.root){
        init {
            binding.root.setOnClickListener{
                val position = adapterPosition
                if (position!= RecyclerView.NO_POSITION){
                    itemClickListener?.onItemClick(position)
                }
                val intent = Intent(requireContext,DetailsActivity::class.java )
                intent.putExtra("MenuItemName",menuItemsName.get(position))
                intent.putExtra("MenuItemImage",MenuImage.get(position))
                requireContext.startActivity(intent)

            }
        }
        fun bind(position: Int) {
            binding.apply {
                menuFoodName.text=menuItemsName[position]
                menuPrice.text=menuItemPrice[position]
                menuImage.setImageResource(MenuImage[position])
            }
        }

    }
    interface OnClickListener {
        fun onItemClick(position: Int)
    }
}





