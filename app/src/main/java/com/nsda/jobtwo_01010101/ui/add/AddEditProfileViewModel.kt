package com.nsda.jobtwo_01010101.ui.add

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.nsda.jobtwo_01010101.data.model.UserProfile
import com.nsda.jobtwo_01010101.data.repository.UserProfileRepository
import kotlinx.coroutines.launch

class AddEditProfileViewModel(application: Application) :
    AndroidViewModel(application) {

    private val repository = UserProfileRepository(application)

    private val _profile = MutableLiveData<UserProfile?>()
    val profile: LiveData<UserProfile?> = _profile

    /**
     * Load profile for EDIT mode
     */
    fun loadProfile(profileId: Long) {
        viewModelScope.launch {
            _profile.value = repository.getById(profileId)
        }
    }

    /**
     * Save new profile
     */
    fun addProfile(profile: UserProfile) {
        viewModelScope.launch {
            repository.insert(profile)
        }
    }

    /**
     * Update existing profile
     */
    fun updateProfile(profile: UserProfile) {
        viewModelScope.launch {
            repository.update(profile)
        }
    }
}
