<template>
  <el-container class="layout">
    <el-aside width="220px" class="aside">
      <div class="brand">Tlias</div>
      <el-menu :default-active="active" router>
        <el-menu-item index="/depts">部门管理</el-menu-item>
        <el-menu-item index="/emps">员工管理</el-menu-item>
        <el-menu-item index="/clazzs">班级管理</el-menu-item>
        <el-menu-item index="/students">学员管理</el-menu-item>
        <el-menu-item index="/report">数据统计</el-menu-item>
        <el-menu-item index="/logs">操作日志</el-menu-item>
      </el-menu>
    </el-aside>
    <el-container>
      <el-header class="header">
        <div class="spacer" />
        <el-dropdown>
          <span class="user">
            {{ auth.user?.name || auth.user?.username }}
          </span>
          <template #dropdown>
            <el-dropdown-menu>
              <el-dropdown-item @click="logout">退出登录</el-dropdown-item>
            </el-dropdown-menu>
          </template>
        </el-dropdown>
      </el-header>
      <el-main class="main">
        <RouterView />
      </el-main>
    </el-container>
  </el-container>
</template>

<script setup lang="ts">
import { computed } from 'vue'
import { useRoute } from 'vue-router'
import { useAuthStore } from '../store/auth'
import { router } from '../router'

const auth = useAuthStore()
const route = useRoute()
const active = computed(() => route.path)

function logout() {
  auth.logout()
  router.replace('/login')
}
</script>

<style scoped>
.layout {
  height: 100vh;
}
.aside {
  border-right: 1px solid var(--el-border-color);
  background: #ffffff;
}
.brand {
  height: 56px;
  display: flex;
  align-items: center;
  padding: 0 16px;
  font-weight: 800;
  letter-spacing: 0.4px;
}
.header {
  display: flex;
  align-items: center;
  border-bottom: 1px solid var(--el-border-color);
  background: #ffffff;
}
.spacer {
  flex: 1;
}
.user {
  cursor: pointer;
  font-weight: 600;
}
.main {
  background: #f5f7fa;
}
</style>

