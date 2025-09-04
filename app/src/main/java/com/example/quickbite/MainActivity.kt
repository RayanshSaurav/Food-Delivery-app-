package com.example.quickbite

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.navigation.NavController
import androidx.navigation.findNavController
import androidx.navigation.ui.setupWithNavController
import com.example.quickbite.databinding.ActivityLoginBinding
import com.example.quickbite.databinding.ActivityMainBinding
import com.example.quickbite.databinding.NotifacationItemBinding
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        var NavController:NavController= findNavController(R.id.fragmentContainerView)
        var bottomNav =findViewById<BottomNavigationView>(R.id.Bottom_nav)
        bottomNav.setupWithNavController(NavController )
        binding.imageButton.setOnClickListener{
         val bottomSheetDialog = Notifaction_Button_Fragment()
            bottomSheetDialog.show(supportFragmentManager,"Test")
        }

   }
}