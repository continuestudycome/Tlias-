<template>
  <div class="login-wrap">
    <el-card class="login-card" shadow="always">
      <div class="title">Tlias 智能学习辅助系统</div>
      <el-form :model="form" :rules="rules" ref="formRef" label-position="top" @keyup.enter="onSubmit">
        <el-form-item label="用户名" prop="username">
          <el-input v-model="form.username" placeholder="请输入用户名" />
        </el-form-item>
        <el-form-item label="密码" prop="password">
          <el-input v-model="form.password" type="password" show-password placeholder="请输入密码" />
        </el-form-item>
        <el-button type="primary" :loading="loading" style="width: 100%" @click="onSubmit">登录</el-button>
      </el-form>
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { reactive, ref } from 'vue'
import type { FormInstance, FormRules } from 'element-plus'
import { ElMessage } from 'element-plus'
import { api } from '../api'
import { useAuthStore } from '../store/auth'
import { router } from '../router'

const auth = useAuthStore()
const loading = ref(false)
const formRef = ref<FormInstance>()

const form = reactive({
  username: '',
  password: '',
})

const rules: FormRules = {
  username: [{ required: true, message: '请输入用户名', trigger: 'blur' }],
  password: [{ required: true, message: '请输入密码', trigger: 'blur' }],
}

async function onSubmit() {
  await formRef.value?.validate()
  loading.value = true
  try {
    const res = await api.login(form)
    if (res.code !== 1) {
      ElMessage.error(res.msg || '登录失败')
      return
    }
    auth.setLogin(res.data.token, { id: res.data.id, username: res.data.username, name: res.data.name })
    ElMessage.success('登录成功')
    router.replace('/')
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.login-wrap {
  min-height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  background: radial-gradient(1200px 600px at 10% 10%, #e6f4ff, transparent),
    radial-gradient(1000px 500px at 90% 20%, #f0f5ff, transparent), #f5f7fa;
  padding: 24px;
}
.login-card {
  width: 420px;
  border-radius: 12px;
}
.title {
  font-size: 18px;
  font-weight: 700;
  margin-bottom: 14px;
}
</style>

