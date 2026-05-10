<template>
  <el-container style="height: 100%">
    <el-header v-if="!isAuthPage" class="app-header">
      <div class="logo" @click="$router.push('/')">🏥 在线挂号系统</div>
      <div class="nav">
        <el-menu mode="horizontal" :router="true" :default-active="$route.path" :ellipsis="false">
          <el-menu-item index="/">首页</el-menu-item>
          <el-menu-item index="/departments">挂号</el-menu-item>
          <el-menu-item index="/appointments" v-if="userStore.token">我的预约</el-menu-item>
          <el-menu-item index="/patients" v-if="userStore.token">就诊人</el-menu-item>
          <el-menu-item index="/admin" v-if="userStore.role === 'ADMIN'">管理后台</el-menu-item>
        </el-menu>
        <div class="user-area">
          <template v-if="userStore.token">
            <span class="welcome">您好，{{ userStore.nickname }}</span>
            <el-button size="small" link @click="logout">退出</el-button>
          </template>
          <template v-else>
            <el-button size="small" type="primary" @click="$router.push('/login')">登录</el-button>
            <el-button size="small" @click="$router.push('/register')">注册</el-button>
          </template>
        </div>
      </div>
    </el-header>
    <el-main style="padding: 0">
      <router-view />
    </el-main>
  </el-container>
</template>

<script setup lang="ts">
import { computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { useUserStore } from './stores/user'

const route = useRoute()
const router = useRouter()
const userStore = useUserStore()

const isAuthPage = computed(() => ['/login', '/register'].includes(route.path))

const logout = () => {
  userStore.logout()
  router.push('/login')
}
</script>

<style scoped>
.app-header {
  background: #fff;
  border-bottom: 1px solid #ebeef5;
  display: flex;
  align-items: center;
  padding: 0 24px;
  height: 60px;
}

.logo {
  font-size: 20px;
  font-weight: bold;
  margin-right: 32px;
  cursor: pointer;
  color: #409eff;
}

.nav {
  flex: 1;
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.user-area {
  display: flex;
  align-items: center;
  gap: 8px;
}

.welcome {
  margin-right: 8px;
  color: #606266;
}
</style>
