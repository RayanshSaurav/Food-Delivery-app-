package com.example.quickbite.Fragment

import android.os.Bundle
import android.os.TestLooperManager
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import com.denzcoskun.imageslider.constants.ScaleTypes
import com.denzcoskun.imageslider.interfaces.ItemClickListener
import com.denzcoskun.imageslider.models.SlideModel
import com.example.quickbite.MenuButtonSheetFragment
import com.example.quickbite.R
import com.example.quickbite.adapter.PopularAddaptar
import com.example.quickbite.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {
    private lateinit var binding: FragmentHomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // Inflate the layout for this fragment
        binding = FragmentHomeBinding.inflate(inflater,container,false)
        binding.viewAllmenu.setOnClickListener{
            val bottomSheetDialog=MenuButtonSheetFragment()
            bottomSheetDialog.show(parentFragmentManager, "Test")
        }
        return binding.root


    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val imageList =ArrayList<SlideModel>()
        imageList.add(SlideModel(R.drawable.banner1,ScaleTypes.FIT))
        imageList.add(SlideModel(R.drawable.banner2,ScaleTypes.FIT))
        imageList.add(SlideModel(R.drawable.banner3,ScaleTypes.FIT))

        val imageSlider = binding.imageSlider
        imageSlider.setImageList(imageList)
        imageSlider.setImageList(imageList, ScaleTypes.FIT)
        imageSlider.setItemClickListener(object :ItemClickListener{
            override fun doubleClick(position: Int) {
                TODO("Not yet implemented")
            }

            override fun onItemSelected(position: Int) {
            val itemPosition =imageList[position]
            val itemMessage="Selected Image $position"
            Toast.makeText(requireContext(),itemMessage,Toast.LENGTH_SHORT).show()
            }
            }
        )

        val foodName = listOf("Burger","sandwich","momo","sandwich","pizza","French Fries" )
        val price = listOf("₹49","₹99","₹199","₹249","₹399","₹199")
        val populerFoodImage = listOf(R.drawable.burger,
            R.drawable.sandwich,
            R.drawable.momo,
            R.drawable.sandwich,
            R.drawable.pizza,
            R.drawable.french_fries)
        val adapter =PopularAddaptar(foodName,price,populerFoodImage,requireContext())
        binding.PopulerRecycleview.layoutManager=LinearLayoutManager(requireContext())
        binding.PopulerRecycleview.adapter =adapter
    }

    companion object {


    }
}