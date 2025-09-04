package com.example.quickbite.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.example.quickbite.databinding.CartItemBinding

class CartAddpatar (private val carItems:MutableList<String>,private val CartItemPrice:MutableList<String>,private  val  CartImage:MutableList<Int>): RecyclerView.Adapter<CartAddpatar.CartViewHolder>() {

private val itemQuantities =IntArray(carItems.size){1}
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
       val binding=CartItemBinding.inflate(LayoutInflater.from(parent.context),parent,false)
        return CartViewHolder(binding)
    }


    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        holder.bind(position)
    }


    override fun getItemCount(): Int =carItems.size


    inner class CartViewHolder(private val binding: CartItemBinding) :ViewHolder(binding.root){
        fun bind(position: Int) {
            binding.apply {
                val quantity = itemQuantities[position]
                CartFoodName.text = carItems[position]
                CartFoodPrice.text = CartItemPrice[position]
                cartImage.setImageResource(CartImage[position])
                cartItemquantity.text = quantity.toString()

                minusButton.setOnClickListener {
                    deceaseQuantity(position)
                }
                plusButton.setOnClickListener {
                    increaseQuantity(position)
                }

                deletButton.setOnClickListener {
                    val itemPosition =adapterPosition
                    if (itemPosition != RecyclerView.NO_POSITION){
                        deleteItem(itemPosition)
                    }
                }
            }
        }


           private fun deceaseQuantity(position: Int) {
               if (itemQuantities[position] > 1) {
                   itemQuantities[position]--
                   binding.cartItemquantity.text = itemQuantities[position].toString()
               }
           }
            private  fun increaseQuantity(position: Int) {
                if (itemQuantities[position] < 2) {
                    itemQuantities[position]++
                    binding.cartItemquantity.text = itemQuantities[position].toString()
                }
            }
            fun deleteItem(position: Int){
                carItems.removeAt(position)
                CartImage.removeAt(position)
                CartItemPrice.removeAt(position)
                notifyItemRemoved(position)
                notifyItemRangeChanged(position,carItems.size)
            }
        }
    }