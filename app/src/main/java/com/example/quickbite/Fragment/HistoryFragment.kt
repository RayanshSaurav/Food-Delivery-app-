package com.example.quickbite.Fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.quickbite.R
import com.example.quickbite.adapter.BuyAgainAdapter
import com.example.quickbite.databinding.FragmentHistoryBinding

class HistoryFragment : Fragment() {
    private  lateinit var binding:FragmentHistoryBinding

    private lateinit var buyAgainAdapter: BuyAgainAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        binding = FragmentHistoryBinding.inflate(layoutInflater,container,false)
        setupRecyclerView()
        return binding.root
    }

    private fun setupRecyclerView(){
        val buyAgainFoodName = arrayListOf("Food 1","Food 2","Food 3","Food 4")
        val buyAgainFoodPrice = arrayListOf("₹49","₹99","₹199","₹149")
        val buyAgainFoodImage = arrayListOf(R.drawable.menu1,R.drawable.menu2,R.drawable.menu3,R.drawable.menu7)
        buyAgainAdapter= BuyAgainAdapter(buyAgainFoodName,buyAgainFoodPrice,buyAgainFoodImage)
        binding.BuyAgainRecycleView.adapter=buyAgainAdapter
        binding.BuyAgainRecycleView.layoutManager=LinearLayoutManager(requireContext())
    }
    companion object {

    }
}