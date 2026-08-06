package com.example.untitled1

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.untitled1.databinding.ActivityLoginScreenActvityBinding

class LoginScreenActvity : AppCompatActivity() {
    lateinit var binding: ActivityLoginScreenActvityBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding= ActivityLoginScreenActvityBinding.inflate(layoutInflater)

        setContentView(binding.root)
  binding.button.setOnClickListener {

      Toast.makeText("")
  }


    }
}