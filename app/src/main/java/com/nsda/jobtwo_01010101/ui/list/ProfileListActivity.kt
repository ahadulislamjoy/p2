package com.nsda.jobtwo_01010101.ui.list

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.nsda.jobtwo_01010101.databinding.ActivityProfileListBinding
import com.nsda.jobtwo_01010101.ui.add.AddProfileActivity
import com.nsda.jobtwo_01010101.ui.detail.SingleProfileActivity

class ProfileListActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProfileListBinding
    private lateinit var vm: ProfileListViewModel
    private lateinit var adapter: ProfileAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProfileListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        vm = ViewModelProvider(this)[ProfileListViewModel::class.java]

        adapter = ProfileAdapter(
            onOpen = { profile ->
                startActivity(
                    Intent(this, SingleProfileActivity::class.java)
                        .putExtra(SingleProfileActivity.EXTRA_ID, profile.id)
                )
            },
            onEdit = { profile ->
                startActivity(
                    Intent(this, AddProfileActivity::class.java)
                        .putExtra(AddProfileActivity.EXTRA_EDIT_ID, profile.id)
                )
            },
            onDelete = { profile ->
                vm.deleteProfile(profile.id)
            }
        )

        binding.recyclerProfiles.layoutManager = LinearLayoutManager(this)
        binding.recyclerProfiles.adapter = adapter

        binding.fabAdd.setOnClickListener {
            startActivity(Intent(this, AddProfileActivity::class.java))
        }

        vm.profiles.observe(this) { list ->
            adapter.submitList(list)
            binding.txtEmpty.visibility = if (list.isEmpty()) View.VISIBLE else View.GONE
        }

        vm.totalCount.observe(this) { count ->
            binding.txtTotal.text = "Total Profiles: $count"
        }
    }

    override fun onResume() {
        super.onResume()
        vm.refresh()
    }
}
