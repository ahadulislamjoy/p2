package com.nsda.jobtwo_01010101.ui.add

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.nsda.jobtwo_01010101.data.model.UserProfile
import com.nsda.jobtwo_01010101.databinding.ActivityAddProfileBinding

class AddProfileActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddProfileBinding
    private lateinit var viewModel: AddEditProfileViewModel

    private var editId: Long = -1L

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityAddProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = ViewModelProvider(this)[AddEditProfileViewModel::class.java]

        editId = intent.getLongExtra(EXTRA_EDIT_ID, -1L)
        if (editId != -1L) {
            // EDIT MODE
            binding.txtTitle.text = "Edit Profile"
            viewModel.loadProfile(editId)
            viewModel.profile.observe(this) { profile ->
                profile ?: return@observe
                binding.edtName.setText(profile.name)
                binding.edtEmail.setText(profile.email)
                binding.edtDob.setText(profile.dateOfBirth)
                binding.edtDistrict.setText(profile.district)
                binding.edtMobile.setText(profile.mobile)
            }
        } else {
            binding.txtTitle.text = "Add Profile"
        }

        binding.btnSave.setOnClickListener {
            val name = binding.edtName.text.toString().trim()
            val email = binding.edtEmail.text.toString().trim()
            val dob = binding.edtDob.text.toString().trim()
            val district = binding.edtDistrict.text.toString().trim()
            val mobile = binding.edtMobile.text.toString().trim()

            if (name.isEmpty()) { binding.edtName.error = "Name required"; return@setOnClickListener }
            if (email.isEmpty()) { binding.edtEmail.error = "Email required"; return@setOnClickListener }
            if (dob.isEmpty()) { binding.edtDob.error = "Date of Birth required"; return@setOnClickListener }
            if (district.isEmpty()) { binding.edtDistrict.error = "District required"; return@setOnClickListener }
            if (mobile.isEmpty()) { binding.edtMobile.error = "Mobile required"; return@setOnClickListener }

            val profile = UserProfile(
                id = if (editId == -1L) 0L else editId,
                name = name,
                email = email,
                dateOfBirth = dob,
                district = district,
                mobile = mobile
            )

            if (editId == -1L) {
                viewModel.addProfile(profile)
            } else {
                viewModel.updateProfile(profile)
            }

            finish()
        }
    }

    companion object {
        const val EXTRA_EDIT_ID = "extra_edit_id"
    }
}
