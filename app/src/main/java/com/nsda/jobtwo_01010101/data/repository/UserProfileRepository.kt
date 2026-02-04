package com.nsda.jobtwo_01010101.data.repository

import android.content.ContentValues
import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.nsda.jobtwo_01010101.data.local.AppDatabase
import com.nsda.jobtwo_01010101.data.model.UserProfile
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class UserProfileRepository(context: Context) {

    private val dbHelper = AppDatabase(context.applicationContext)

    private val profilesLive = MutableLiveData<List<UserProfile>>()
    private val countLive = MutableLiveData<Int>()

    fun profiles(): LiveData<List<UserProfile>> = profilesLive
    fun count(): LiveData<Int> = countLive

    suspend fun refresh() = withContext(Dispatchers.IO) {
        val list = getAllInternal()
        profilesLive.postValue(list)
        countLive.postValue(list.size)
    }

    suspend fun insert(profile: UserProfile) = withContext(Dispatchers.IO) {
        val db = dbHelper.writableDatabase
        val cv = ContentValues().apply {
            put(AppDatabase.COL_NAME, profile.name)
            put(AppDatabase.COL_EMAIL, profile.email)
            put(AppDatabase.COL_DOB, profile.dateOfBirth)
            put(AppDatabase.COL_DISTRICT, profile.district)
            put(AppDatabase.COL_MOBILE, profile.mobile)
        }
        db.insert(AppDatabase.TABLE_PROFILES, null, cv)
        refresh()
    }

    suspend fun update(profile: UserProfile) = withContext(Dispatchers.IO) {
        val db = dbHelper.writableDatabase
        val cv = ContentValues().apply {
            put(AppDatabase.COL_NAME, profile.name)
            put(AppDatabase.COL_EMAIL, profile.email)
            put(AppDatabase.COL_DOB, profile.dateOfBirth)
            put(AppDatabase.COL_DISTRICT, profile.district)
            put(AppDatabase.COL_MOBILE, profile.mobile)
        }
        db.update(
            AppDatabase.TABLE_PROFILES,
            cv,
            "${AppDatabase.COL_ID}=?",
            arrayOf(profile.id.toString())
        )
        refresh()
    }

    suspend fun delete(id: Long) = withContext(Dispatchers.IO) {
        val db = dbHelper.writableDatabase
        db.delete(
            AppDatabase.TABLE_PROFILES,
            "${AppDatabase.COL_ID}=?",
            arrayOf(id.toString())
        )
        refresh()
    }

    suspend fun getById(id: Long): UserProfile? = withContext(Dispatchers.IO) {
        val db = dbHelper.readableDatabase
        val c = db.query(
            AppDatabase.TABLE_PROFILES,
            null,
            "${AppDatabase.COL_ID}=?",
            arrayOf(id.toString()),
            null,
            null,
            null,
            "1"
        )
        c.use {
            if (!it.moveToFirst()) return@withContext null
            return@withContext UserProfile(
                id = it.getLong(it.getColumnIndexOrThrow(AppDatabase.COL_ID)),
                name = it.getString(it.getColumnIndexOrThrow(AppDatabase.COL_NAME)),
                email = it.getString(it.getColumnIndexOrThrow(AppDatabase.COL_EMAIL)),
                dateOfBirth = it.getString(it.getColumnIndexOrThrow(AppDatabase.COL_DOB)),
                district = it.getString(it.getColumnIndexOrThrow(AppDatabase.COL_DISTRICT)),
                mobile = it.getString(it.getColumnIndexOrThrow(AppDatabase.COL_MOBILE))
            )
        }
    }

    private fun getAllInternal(): List<UserProfile> {
        val db = dbHelper.readableDatabase
        val list = mutableListOf<UserProfile>()
        val c = db.query(
            AppDatabase.TABLE_PROFILES,
            null,
            null,
            null,
            null,
            null,
            "${AppDatabase.COL_ID} DESC"
        )
        c.use {
            while (it.moveToNext()) {
                list.add(
                    UserProfile(
                        id = it.getLong(it.getColumnIndexOrThrow(AppDatabase.COL_ID)),
                        name = it.getString(it.getColumnIndexOrThrow(AppDatabase.COL_NAME)),
                        email = it.getString(it.getColumnIndexOrThrow(AppDatabase.COL_EMAIL)),
                        dateOfBirth = it.getString(it.getColumnIndexOrThrow(AppDatabase.COL_DOB)),
                        district = it.getString(it.getColumnIndexOrThrow(AppDatabase.COL_DISTRICT)),
                        mobile = it.getString(it.getColumnIndexOrThrow(AppDatabase.COL_MOBILE))
                    )
                )
            }
        }
        return list
    }
}
