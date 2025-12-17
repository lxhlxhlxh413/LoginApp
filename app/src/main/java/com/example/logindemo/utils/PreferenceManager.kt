package com.example.logindemo.utils

import android.content.Context
import android.content.SharedPreferences

object PreferenceManager {
    private const val PREFS_NAME = "login_app_prefs"

    private fun getSharedPreferences(context: Context): SharedPreferences {
        return context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    }

    // 保存登录状态
    fun saveLoginState(context: Context, isLoggedIn: Boolean) {
        val editor = getSharedPreferences(context).edit()
        editor.putBoolean("is_logged_in", isLoggedIn)
        editor.apply()
    }

    // 获取登录状态
    fun getLoginState(context: Context): Boolean {
        return getSharedPreferences(context).getBoolean("is_logged_in", false)
    }

    // 保存用户信息
    fun saveUserInfo(context: Context, key: String, value: String) {
        val editor = getSharedPreferences(context).edit()
        editor.putString(key, value)
        editor.apply()
    }

    // 获取用户信息
    fun getUserInfo(context: Context, key: String): String {
        return getSharedPreferences(context).getString(key, "") ?: ""
    }

    // 清除所有数据（退出登录）
    fun clearAllData(context: Context) {
        val editor = getSharedPreferences(context).edit()
        editor.clear()
        editor.apply()
    }
}