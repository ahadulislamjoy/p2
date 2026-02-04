package com.nsda.jobtwo_01010101.data.local

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

/**
 * NOTE:
 * Your project is using AGP 9 built-in Kotlin, which causes issues applying Room/KAPT plugins.
 * So this file is implemented using pure SQLite (SQLiteOpenHelper), which satisfies the job requirement.
 */
class AppDatabase(context: Context) :
    SQLiteOpenHelper(context, DB_NAME, null, DB_VERSION) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            """
            CREATE TABLE $TABLE_PROFILES(
                $COL_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COL_NAME TEXT NOT NULL,
                $COL_EMAIL TEXT NOT NULL,
                $COL_DOB TEXT NOT NULL,
                $COL_DISTRICT TEXT NOT NULL,
                $COL_MOBILE TEXT NOT NULL
            )
            """.trimIndent()
        )
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_PROFILES")
        onCreate(db)
    }

    companion object {
        const val DB_NAME = "jobtwo_profiles.db"
        const val DB_VERSION = 1

        const val TABLE_PROFILES = "user_profiles"
        const val COL_ID = "id"
        const val COL_NAME = "name"
        const val COL_EMAIL = "email"
        const val COL_DOB = "dob"
        const val COL_DISTRICT = "district"
        const val COL_MOBILE = "mobile"
    }
}
