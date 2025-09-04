package com.example.quickbite.Fragment

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.quickbite.CongratsButtomSheet
import com.example.quickbite.PayOutActivity
import com.example.quickbite.R
import com.example.quickbite.adapter.CartAddpatar
import com.example.quickbite.databinding.CartItemBinding
import com.example.quickbite.databinding.FragmentCartBinding

class CartFragment : Fragment() {
    private lateinit var  binding: FragmentCartBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
       binding =FragmentCartBinding.inflate(inflater,container,false)

        val cartFoodName = listOf("Burger","sandwich","momo","sandwich","pizza","French Fries",)
        val cartItemPrice = listOf("₹49","₹99","₹199","₹249","₹399","₹199")
        val cartImage = listOf(
            R.drawable.burger,
            R.drawable.sandwich,
            R.drawable.momo,
            R.drawable.sandwich,
            R.drawable.pizza,
            R.drawable.french_fries
        )

val adapter =CartAddpatar(ArrayList(cartFoodName),ArrayList(cartItemPrice),ArrayList(cartImage))
        binding.cardRecycleView.layoutManager =LinearLayoutManager(requireContext())
        binding.cardRecycleView.adapter =adapter
        binding.processButton.setOnClickListener {
            val intent =Intent(requireContext(),PayOutActivity::class.java)
            startActivity(intent)
        }


        return binding.root
    }

    companion object {


    }
}