package com.nsda.jobtwo_01010101.ui.list

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.nsda.jobtwo_01010101.data.model.UserProfile
import com.nsda.jobtwo_01010101.databinding.RowProfileBinding

class ProfileAdapter(
    private val onOpen: (UserProfile) -> Unit,
    private val onEdit: (UserProfile) -> Unit,
    private val onDelete: (UserProfile) -> Unit
) : ListAdapter<UserProfile, ProfileAdapter.VH>(Diff) {

    object Diff : DiffUtil.ItemCallback<UserProfile>() {
        override fun areItemsTheSame(oldItem: UserProfile, newItem: UserProfile) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: UserProfile, newItem: UserProfile) = oldItem == newItem
    }

    inner class VH(val binding: RowProfileBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val binding = RowProfileBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(binding)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val profile = getItem(position)
        holder.binding.txtName.text = profile.name
        holder.binding.txtEmail.text = profile.email
        holder.binding.root.setOnClickListener { onOpen(profile) }
        holder.binding.btnEdit.setOnClickListener { onEdit(profile) }
        holder.binding.btnDelete.setOnClickListener { onDelete(profile) }
    }
}
