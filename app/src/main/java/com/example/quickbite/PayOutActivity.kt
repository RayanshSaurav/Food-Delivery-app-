package com.example.quickbite

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.quickbite.databinding.ActivityMainBinding
import com.example.quickbite.databinding.ActivityPayOutBinding

class PayOutActivity : AppCompatActivity() {

    lateinit var binding: ActivityPayOutBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding =ActivityPayOutBinding.inflate(layoutInflater)

        enableEdgeToEdge()
        setContentView( binding.root)

        binding.PlaceMyHolder.setOnClickListener {

            val  bottomSheetDeialog = CongratsButtomSheet()
            bottomSheetDeialog.show(supportFragmentManager,"Test")

        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}