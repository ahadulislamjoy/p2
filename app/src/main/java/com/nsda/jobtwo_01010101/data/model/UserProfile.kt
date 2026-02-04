package com.nsda.jobtwo_01010101.data.model

data class UserProfile(
    val id: Long = 0L,
    val name: String,
    val email: String,
    val dateOfBirth: String,
    val district: String,
    val mobile: String
)
