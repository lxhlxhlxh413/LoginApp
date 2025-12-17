package com.example.logindemo

import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.logindemo.utils.PreferenceManager

class ProfileActivity : AppCompatActivity() {

    private lateinit var tvUsername: TextView
    private lateinit var tvSignature: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        // 初始化视图
        initViews()

        // 从 SharedPreferences 加载用户信息
        loadUserInfo()

        // 设置点击事件
        setupClickListeners()
    }

    private fun initViews() {
        tvUsername = findViewById(R.id.tvUsername)
        tvSignature = findViewById(R.id.tvSignature)
    }

    private fun loadUserInfo() {
        val username = PreferenceManager.getUserInfo(this, "username")
        val signature = PreferenceManager.getUserInfo(this, "signature")

        tvUsername.text = if (username.isNotEmpty()) username else "用户"
        tvSignature.text = if (signature.isNotEmpty()) signature else "请登录您的登录App"
    }

    private fun setupClickListeners() {
        val items = mapOf(
            R.id.layoutPersonalInfo to "个人信息",
            R.id.layoutPassword to "密码锁藏",
            R.id.layoutHistory to "浏览历史",
            R.id.layoutSettings to "设置",
            R.id.layoutAboutUs to "关于我们",
            R.id.layoutFeedback to "意见反馈"
        )

        items.forEach { (id, text) ->
            findViewById<View>(id).setOnClickListener {
                Toast.makeText(this, "点击了：$text", Toast.LENGTH_SHORT).show()
            }
        }
    }
}