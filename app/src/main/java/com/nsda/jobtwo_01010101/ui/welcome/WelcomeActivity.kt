package com.nsda.jobtwo_01010101.ui.welcome

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.nsda.jobtwo_01010101.databinding.ActivityWelcomeBinding
import com.nsda.jobtwo_01010101.ui.list.ProfileListActivity

class WelcomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityWelcomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityWelcomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnProfileList.setOnClickListener {
            startActivity(Intent(this, ProfileListActivity::class.java))
        }
    }
}
