package com.nsda.jobtwo_01010101.ui.list

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.nsda.jobtwo_01010101.data.model.UserProfile
import com.nsda.jobtwo_01010101.data.repository.UserProfileRepository
import kotlinx.coroutines.launch

class ProfileListViewModel(app: Application) : AndroidViewModel(app) {

    private val repo = UserProfileRepository(app)

    val profiles: LiveData<List<UserProfile>> = repo.profiles()
    val totalCount: LiveData<Int> = repo.count()

    fun refresh() {
        viewModelScope.launch {
            repo.refresh()
        }
    }

    fun deleteProfile(profileId: Long) {
        viewModelScope.launch {
            repo.delete(profileId)
        }
    }
}
