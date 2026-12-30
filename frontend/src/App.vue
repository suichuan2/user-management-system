<template>
  <div style="padding: 20px; font-family: sans-serif;">
    <h2>用户管理系统</h2>

    <!-- 没登录时，显示登录/注册框 -->
    <div v-if="!token">
      <h3>{{ isRegister ? '注册新账号' : '请登录' }}</h3>

      <!-- 如果是注册，多显示一个昵称输入框 -->
      <input v-model="name" placeholder="请输入昵称" v-if="isRegister" /><br /><br v-if="isRegister" />

      <input v-model="username" placeholder="请输入账号" /><br /><br />
      <input v-model="password" type="password" placeholder="请输入密码" /><br /><br />
      <div v-if="isRegister">

        <input v-model="age" placeholder="请输入年龄" /><br /><br />
      </div>
      <!-- 根据状态显示不同的按钮 -->
      <button @click="isRegister ? handleRegister() : handleLogin()">
        {{ isRegister ? '注册' : '登录' }}
      </button>
      <button @click="isRegister = !isRegister" style="margin-left: 10px;">
        切换到{{ isRegister ? '登录' : '注册' }}
      </button>

      <p style="color: red;">{{ message }}</p>
    </div>

    <!-- 登录后的列表页面（保持原样不动） -->
    <div v-else>
      <p>当前登录状态：<strong>已登录</strong> (Token已保存)</p>
      <button @click="fetchUsers">获取用户列表</button>
      <button @click="logout" style="margin-left: 10px;">退出登录</button>
      <ul>
        <li v-for="user in userList" :key="user.id">
          ID: {{ user.id }} | 姓名: {{ user.name }} | 年龄: {{ user.age }}
        </li>
      </ul>
    </div>
  </div>
</template>


<script setup>
import { ref } from 'vue'
import axios from 'axios'

// 定义变量
const isRegister = ref(false)
const name = ref('')
const age=ref('')
const username = ref('admin')
const password = ref('123456')
const token = ref(localStorage.getItem('token') || '') // 从本地缓存读Token
const userList = ref([])
const message = ref('')

// 1. 登录逻辑
const handleLogin = async () => {
  try {
    const res = await axios.post('http://127.0.0.1:8080/login', {
       name: name.value,
      age: age.value,
      username: username.value,
      password: password.value
    })

    // 判断后端返回的 code 是不是 200
    if (res.data.code === 200) {
      // 直接从 data 里拿 Token！
      const tokenStr = res.data.data
      token.value = tokenStr
      localStorage.setItem('token', tokenStr)
      message.value = ''
      alert('登录成功！')
    } else {
      // 如果 code 不是 200，说明密码错了
      message.value = res.data.msg
    }

  } catch (error) {
    message.value = '网络错误或服务器异常'
    console.error(error)
  }
}

// 2. 查用户列表逻辑
const fetchUsers = async () => {
  try {
    // 发 GET 请求，注意要带上 Authorization 请求头（Bearer + 空格 + Token）
    const res = await axios.get('http://127.0.0.1:8080/users', {
      headers: {
        Authorization: 'Bearer ' + token.value
      }
    })
    if (res.data.code === 200) {
      userList.value = res.data.data
    } else { alert(res.data.msg) }
  } catch (error) {
    alert('获取失败，Token可能过期了')
  }
}

// 3. 退出登录
const logout = () => {
  token.value = ''
  localStorage.removeItem('token')
  userList.value = []
}
//注册逻辑
const handleRegister = async () => {
  try {
    const res = await axios.post('http://127.0.0.1:8080/register', {
      name: name.value,
      username: username.value,
      password: password.value
    })
    if (res.data.code === 200) {
      alert(res.data.msg)//提示注册成功
      isRegister.value = false // 自动切回登录页面
    } else {
      message.value = res.data.msg
    }
  } catch (error) {
    message.value = '网络错误或服务器异常'
    console.error(error)
  }
}

</script>
