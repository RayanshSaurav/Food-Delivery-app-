package com.example.quickbite

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.quickbite.adapter.NotifactionAdapter
import com.example.quickbite.databinding.FragmentNotifactionButtonBinding
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

class Notifaction_Button_Fragment : BottomSheetDialogFragment() {

    private lateinit var binding:FragmentNotifactionButtonBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding =FragmentNotifactionButtonBinding.inflate(layoutInflater,container,false)
        val notification= listOf("Your order has been Canceled Successfully","Order has been taken by the driver","Congrats Your Order Placed")
        val notificationImage = listOf(R.drawable.sademoji,R.drawable.icon__3_,R.drawable.group_805)
        val adapter = NotifactionAdapter(
            ArrayList(notification),
            ArrayList(notificationImage)
        )
        binding.notificationRecyclerView.layoutManager= LinearLayoutManager(requireContext())
        binding.notificationRecyclerView.adapter=adapter
        return binding.root
    }

    companion object {

    }
}