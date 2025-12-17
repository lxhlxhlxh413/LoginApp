package com.example.logindemo

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.logindemo.database.UserDatabaseHelper
import com.example.logindemo.utils.PreferenceManager

class LoginActivity : AppCompatActivity() {

    // 声明视图变量
    private lateinit var etEmail: EditText
    private lateinit var etPassword: EditText
    private lateinit var btnLogin: Button
    private lateinit var btnWechatLogin: Button
    private lateinit var btnAppleLogin: Button

    // 声明数据库助手
    private lateinit var dbHelper: UserDatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 检查是否已登录
        if (PreferenceManager.getLoginState(this)) {
            // 如果已登录，直接跳转到个人中心
            startActivity(Intent(this, ProfileActivity::class.java))
            finish()
            return
        }

        setContentView(R.layout.activity_login)

        // 初始化视图
        initViews()

        // 初始化数据库
        dbHelper = UserDatabaseHelper(this)

        // 设置点击监听器
        setupClickListeners()
    }

    /**
     * 初始化所有视图组件
     */
    private fun initViews() {
        etEmail = findViewById(R.id.etEmail)
        etPassword = findViewById(R.id.etPassword)
        btnLogin = findViewById(R.id.btnLogin)
        btnWechatLogin = findViewById(R.id.btnWechatLogin)
        btnAppleLogin = findViewById(R.id.btnAppleLogin)
    }

    /**
     * 设置所有按钮的点击事件
     */
    private fun setupClickListeners() {
        // 登录按钮点击事件
        btnLogin.setOnClickListener {
            performLogin()
        }

        // 微信登录按钮点击事件
        btnWechatLogin.setOnClickListener {
            Toast.makeText(this, "微信登录", Toast.LENGTH_SHORT).show()
        }

        // Apple登录按钮点击事件
        btnAppleLogin.setOnClickListener {
            Toast.makeText(this, "Apple登录", Toast.LENGTH_SHORT).show()
        }
    }

    /**
     * 执行登录逻辑
     */
    private fun performLogin() {
        // 获取输入的值
        val email = etEmail.text.toString().trim()
        val password = etPassword.text.toString().trim()

        // 验证输入是否为空
        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "请输入邮箱和密码", Toast.LENGTH_SHORT).show()
            return
        }

        // 验证邮箱格式
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            Toast.makeText(this, "邮箱格式不正确", Toast.LENGTH_SHORT).show()
            return
        }

        // 验证密码长度
        if (password.length < 6) {
            Toast.makeText(this, "密码至少6位", Toast.LENGTH_SHORT).show()
            return
        }

        // 验证用户信息
        if (dbHelper.validateUser(email, password)) {
            // 登录成功
            onLoginSuccess(email)
        } else {
            // 登录失败
            onLoginFailure()
        }
    }

    /**
     * 登录成功后的处理
     */
    private fun onLoginSuccess(email: String) {
        // 保存登录状态
        PreferenceManager.saveLoginState(this, true)

        // 保存用户信息
        PreferenceManager.saveUserInfo(this, "email", email)

        // 从邮箱生成用户名
        val username = email.substringBefore("@")
        PreferenceManager.saveUserInfo(this, "username", username)

        // 显示成功提示
        Toast.makeText(this, "登录成功", Toast.LENGTH_SHORT).show()

        // 跳转到个人中心页面
        startActivity(Intent(this, ProfileActivity::class.java))

        // 结束当前Activity
        finish()
    }

    /**
     * 登录失败后的处理
     */
    private fun onLoginFailure() {
        Toast.makeText(this, "账号或密码错误", Toast.LENGTH_SHORT).show()
        etPassword.text.clear() // 清空密码框
    }
}