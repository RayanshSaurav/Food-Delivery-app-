package com.example.quickbite

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.quickbite.adapter.Menuadapter
import com.example.quickbite.databinding.FragmentMenuButtonSheetBinding
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

class MenuButtonSheetFragment : BottomSheetDialogFragment() {

    private lateinit var binding: FragmentMenuButtonSheetBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding=FragmentMenuButtonSheetBinding.inflate(inflater,container,false)
        binding.buttonback.setOnClickListener{
        dismiss()
        }
        val menuFoodName = listOf("Burger","sandwich","momo","sandwich","pizza","French Fries")
        val menuItemPrice = listOf("₹49","₹99","₹199","₹249","₹399","₹199")
        val menuImage = listOf(
            R.drawable.burger,
            R.drawable.sandwich,
            R.drawable.momo,
            R.drawable.sandwich,
            R.drawable.pizza,
            R.drawable.french_fries
        )

        val adapter = Menuadapter(ArrayList(menuFoodName),ArrayList(menuItemPrice),ArrayList(menuImage),requireContext())
        binding.menuRecycleView.layoutManager = LinearLayoutManager(requireContext())
        binding.menuRecycleView.adapter =adapter
        return binding.root
    }

    companion object {

    }
}