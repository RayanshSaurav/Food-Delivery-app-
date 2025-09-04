package com.example.quickbite.adapter

import android.content.ClipData.Item
import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.quickbite.DetailsActivity
import com.example.quickbite.databinding.PopularItemBinding

class PopularAddaptar(private val items:List<String>,private val price:List<String>,private val image:List<Int>,private val requireContext:Context ) : RecyclerView.Adapter<PopularAddaptar.PoplerViewholder>(){

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PoplerViewholder {
        return PoplerViewholder(PopularItemBinding.inflate(LayoutInflater.from(parent.context),parent,false))
    }

    override fun onBindViewHolder(holder: PoplerViewholder, position: Int) {
        val item =items[position]
        val  images = image[position]
        val price = price[position]
        holder.bind(item,price,images)

        holder.imagesView.setOnClickListener{
            val intent = Intent(requireContext, DetailsActivity::class.java )
            intent.putExtra("MenuItemName",item)
            intent.putExtra("MenuItemImage",images)
            requireContext.startActivity(intent)
        }

    }

    override fun getItemCount(): Int {
        return items.size
    }

    class PoplerViewholder(private  val binding: PopularItemBinding):RecyclerView.ViewHolder(binding.root) {
       val imagesView =binding.imageView5
        fun bind(item: String,price: String ,images: Int) {
            binding.FoodNamePopuler.text = item
            binding.PricePopular.text =price
            imagesView.setImageResource(images)


        }

    }

}