package com.example.quickbite

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.quickbite.databinding.ActivityCooseLocationBinding

class CooseLocationActivity : AppCompatActivity() {
        private val binding: ActivityCooseLocationBinding by lazy {
            ActivityCooseLocationBinding.inflate(layoutInflater)
        }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        val localeList:Array<String> = arrayOf("Patna","Bihar")
        val adapter = ArrayAdapter(this,android.R.layout.simple_list_item_1, localeList)
        val autoCompleteTextView:AutoCompleteTextView =binding.ListofLocation
        autoCompleteTextView.setAdapter(adapter)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}
