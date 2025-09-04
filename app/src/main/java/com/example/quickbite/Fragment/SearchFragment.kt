package com.example.quickbite.Fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.widget.SearchView
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.quickbite.R
import com.example.quickbite.adapter.Menuadapter
import com.example.quickbite.databinding.FragmentSearchBinding

class SearchFragment : Fragment() {
    private lateinit var binding:FragmentSearchBinding
    private lateinit var adapter:Menuadapter
    private val orignalFoodName = listOf("Burger","sandwich","momo","item","sandwich","momo")
    private val orignalItemPrice = listOf("₹49","₹99","₹199","₹249","₹399","₹199")
    private val orignalMenuImage= listOf(
        R.drawable.memu5,
        R.drawable.menu2,
        R.drawable.menu3,
        R.drawable.memu6,
        R.drawable.menu7,
        R.drawable.menu8
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }
    private val filterMenuFoodName = mutableListOf<String>()
    private val filterMenuItemPrice = mutableListOf<String>()
    private val filterMenuImage = mutableListOf<Int>()
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding=FragmentSearchBinding.inflate(inflater,container,false)
        adapter =Menuadapter(filterMenuFoodName,filterMenuItemPrice,filterMenuImage,requireContext())
        binding.menuRecycleView.layoutManager =LinearLayoutManager(requireContext())
        binding.menuRecycleView.adapter=adapter
       setupSearchView()
        showAllMenu()
        return binding.root
    }

    private fun showAllMenu() {
        filterMenuFoodName.clear()
        filterMenuItemPrice.clear()
        filterMenuImage.clear()

        filterMenuFoodName.addAll(orignalFoodName)
        filterMenuItemPrice.addAll(orignalItemPrice)
        filterMenuImage.addAll(orignalMenuImage)

        adapter.notifyDataSetChanged()
    }

    private fun setupSearchView() {
        binding.searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String): Boolean {
                filterMenuItems(query)
                return true
            }

            override fun onQueryTextChange(newText: String): Boolean {
               filterMenuItems(newText)
                return true

            }
        })
    }

    private fun filterMenuItems(query: String) {
        filterMenuFoodName.clear()
        filterMenuItemPrice.clear()
        filterMenuImage.clear()

        orignalFoodName.forEachIndexed{index, foodName ->

            if (foodName.contains(query,ignoreCase = true)){
                filterMenuFoodName.add(foodName)
                filterMenuItemPrice.add(orignalItemPrice[index])
                filterMenuImage.add(orignalMenuImage[index])
            }
        }
    adapter.notifyDataSetChanged()
    }

    companion object {

    }
}
