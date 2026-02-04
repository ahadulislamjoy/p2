package com.nsda.jobtwo_01010101.ui.detail

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.nsda.jobtwo_01010101.databinding.ActivitySingleProfileBinding

class SingleProfileActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySingleProfileBinding
    private lateinit var viewModel: ProfileDetailViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivitySingleProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = ViewModelProvider(this)[ProfileDetailViewModel::class.java]

        val profileId = intent.getLongExtra(EXTRA_ID, -1L)
        if (profileId != -1L) {
            viewModel.loadProfile(profileId)
        }

        viewModel.profile.observe(this) { profile ->
            profile ?: return@observe
            binding.txtName.text = "Name: ${profile.name}"
            binding.txtEmail.text = "Email: ${profile.email}"
            binding.txtDob.text = "Date of Birth: ${profile.dateOfBirth}"
            binding.txtDistrict.text = "District: ${profile.district}"
            binding.txtMobile.text = "Mobile: ${profile.mobile}"
        }

        binding.btnDelete.setOnClickListener {
            if (profileId != -1L) {
                viewModel.deleteProfile(profileId)
                finish()
            }
        }
    }

    companion object {
        const val EXTRA_ID = "profile_id"
    }
}
