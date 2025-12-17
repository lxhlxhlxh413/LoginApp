package com.example.logindemo.database

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class UserDatabaseHelper(context: Context) : SQLiteOpenHelper(
    context, DATABASE_NAME, null, DATABASE_VERSION
) {
    companion object {
        private const val DATABASE_NAME = "UserDB.db"
        private const val DATABASE_VERSION = 1
        private const val TABLE_USERS = "users"
        private const val COLUMN_ID = "id"
        private const val COLUMN_EMAIL = "email"
        private const val COLUMN_PASSWORD = "password"
        private const val COLUMN_USERNAME = "username"
    }

    override fun onCreate(db: SQLiteDatabase) {
        val createTable = """
            CREATE TABLE $TABLE_USERS (
                $COLUMN_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COLUMN_EMAIL TEXT UNIQUE NOT NULL,
                $COLUMN_PASSWORD TEXT NOT NULL,
                $COLUMN_USERNAME TEXT
            )
        """.trimIndent()
        db.execSQL(createTable)

        // 插入初始用户数据
        insertInitialUser(db)
    }

    private fun insertInitialUser(db: SQLiteDatabase) {
        // 插入测试用户
        val testUsers = listOf(
            arrayOf("test@example.com", "123456", "测试用户"),
            arrayOf("user@example.com", "123456", "普通用户"),
            arrayOf("admin@example.com", "admin123", "管理员")
        )

        testUsers.forEach { userData ->
            val values = ContentValues().apply {
                put(COLUMN_EMAIL, userData[0])
                put(COLUMN_PASSWORD, userData[1])
                put(COLUMN_USERNAME, userData[2])
            }
            db.insert(TABLE_USERS, null, values)
        }
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_USERS")
        onCreate(db)
    }

    fun validateUser(email: String, password: String): Boolean {
        val db = readableDatabase
        val query = """
            SELECT * FROM $TABLE_USERS 
            WHERE $COLUMN_EMAIL = ? AND $COLUMN_PASSWORD = ?
        """.trimIndent()

        val cursor = db.rawQuery(query, arrayOf(email, password))
        val isValid = cursor.count > 0
        cursor.close()
        return isValid
    }

    fun getUserByEmail(email: String): String? {
        val db = readableDatabase
        val query = """
            SELECT $COLUMN_USERNAME FROM $TABLE_USERS 
            WHERE $COLUMN_EMAIL = ?
        """.trimIndent()

        val cursor = db.rawQuery(query, arrayOf(email))
        var username: String? = null
        if (cursor.moveToFirst()) {
            username = cursor.getString(0)
        }
        cursor.close()
        return username
    }
}