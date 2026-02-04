package com.nsda.jobtwo_01010101.ui.detail

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.nsda.jobtwo_01010101.data.model.UserProfile
import com.nsda.jobtwo_01010101.data.repository.UserProfileRepository
import kotlinx.coroutines.launch

class ProfileDetailViewModel(application: Application) :
    AndroidViewModel(application) {

    private val repository = UserProfileRepository(application)

    private val _profile = MutableLiveData<UserProfile?>()
    val profile: LiveData<UserProfile?> = _profile

    /**
     * Load profile details by ID
     */
    fun loadProfile(profileId: Long) {
        viewModelScope.launch {
            _profile.value = repository.getById(profileId)
        }
    }

    /**
     * Delete profile
     */
    fun deleteProfile(profileId: Long) {
        viewModelScope.launch {
            repository.delete(profileId)
        }
    }
}
