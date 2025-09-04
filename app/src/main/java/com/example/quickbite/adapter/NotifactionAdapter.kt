package com.example.quickbite.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.quickbite.databinding.NotifacationItemBinding

class NotifactionAdapter(private var notification:ArrayList<String>,private var notificationImage :ArrayList<Int>): RecyclerView.Adapter<NotifactionAdapter.NotificationViewHolder>() {


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NotificationViewHolder {
       val binding =NotifacationItemBinding.inflate(LayoutInflater.from(parent.context),parent,false)
        return NotificationViewHolder(binding)
    }

    override fun onBindViewHolder(holder: NotificationViewHolder, position: Int) {
        holder.bind(position)
    }
    override fun getItemCount(): Int = notification.size
    inner class NotificationViewHolder(private val binding: NotifacationItemBinding):RecyclerView.ViewHolder(binding.root) {
        fun bind(position: Int) {
            binding.apply {
                tNotifactionTextView.text=notification[position]
                NotifactionImageView.setImageResource(notificationImage[position])
            }
        }

    }
}