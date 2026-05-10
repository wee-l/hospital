<template>
  <div class="auth-layout">
    <div class="auth-side">
      <div class="auth-branding">
        <div class="auth-logo">✚</div>
        <h2>云诊挂号</h2>
        <p>在线医疗服务平台</p>
      </div>
      <div class="auth-illustration">
        <div class="illus-card">
          <div class="illus-icon">🏥</div>
          <div class="illus-text">覆盖多科室<br/>专家资源</div>
        </div>
        <div class="illus-card">
          <div class="illus-icon">📱</div>
          <div class="illus-text">在线预约<br/>无需排队</div>
        </div>
        <div class="illus-card">
          <div class="illus-icon">👨‍👩‍👧‍👦</div>
          <div class="illus-text">一个账号<br/>全家可用</div>
        </div>
      </div>
    </div>
    <div class="auth-main">
      <div class="auth-card">
        <div class="auth-header">
          <h1>欢迎回来</h1>
          <p>登录您的账号继续使用</p>
        </div>
        <form class="auth-form" @submit.prevent="onSubmit">
          <div class="form-group">
            <label>手机号 / 邮箱</label>
            <div class="input-wrapper">
              <svg class="input-icon" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="#94a3b8" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><rect x="2" y="2" width="20" height="20" rx="4"/><line x1="22" y1="6" x2="12" y2="13"/><line x1="2" y1="6" x2="12" y2="13"/></svg>
              <input v-model="form.account" type="text" placeholder="请输入手机号或邮箱" />
            </div>
          </div>
          <div class="form-group">
            <label>密码</label>
            <div class="input-wrapper">
              <svg class="input-icon" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="#94a3b8" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><rect x="3" y="11" width="18" height="11" rx="2" ry="2"/><path d="M7 11V7a5 5 0 0 1 10 0v4"/></svg>
              <input v-model="form.password" type="password" placeholder="请输入密码" />
            </div>
          </div>
          <div class="test-accounts">
            <div class="test-title">📋 测试账号</div>
            <div class="test-row">
              <div class="test-role">
                <span class="test-badge badge-user">患者</span>
              </div>
              <code>13900000001</code>
              <span class="test-sep">/</span>
              <code>123456</code>
            </div>
            <div class="test-row">
              <div class="test-role">
                <span class="test-badge badge-admin">管理员</span>
              </div>
              <code>13800000000</code>
              <span class="test-sep">/</span>
              <code>123456</code>
            </div>
          </div>
          <button type="submit" class="submit-btn" :disabled="loading">
            <span v-if="!loading">登录</span>
            <span v-else>登录中...</span>
          </button>
        </form>
        <div class="auth-footer">
          还没有账号？<router-link to="/register">立即注册</router-link>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { reactive, ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { authApi } from '@/api'
import { useUserStore } from '@/stores/user'

const router = useRouter()
const route = useRoute()
const userStore = useUserStore()

const form = reactive({ account: '', password: '' })
const loading = ref(false)

const onSubmit = async () => {
  if (!form.account || !form.password) {
    ElMessage.warning('请输入账号和密码')
    return
  }
  loading.value = true
  try {
    const data: any = await authApi.login(form)
    userStore.setLogin(data)
    ElMessage.success('登录成功')
    const redirect = (route.query.redirect as string) || '/'
    router.push(redirect)
  } catch (e: any) {
    ElMessage.error(e?.message || '登录失败，请检查账号密码')
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.auth-layout {
  display: flex;
  min-height: 100vh;
}

/* Left Side - Branding */
.auth-side {
  flex: 0 0 380px;
  background: linear-gradient(135deg, #0f172a 0%, #1e293b 100%);
  padding: 48px 32px;
  display: flex;
  flex-direction: column;
  justify-content: center;
  gap: 40px;
}

.auth-branding {
  text-align: center;
}

.auth-logo {
  width: 56px;
  height: 56px;
  border-radius: 16px;
  background: linear-gradient(135deg, #0891b2, #0e7490);
  color: white;
  font-size: 28px;
  font-weight: 800;
  display: flex;
  align-items: center;
  justify-content: center;
  margin: 0 auto 16px;
}

.auth-branding h2 {
  color: white;
  font-size: 22px;
  font-weight: 700;
  margin: 0 0 6px;
}

.auth-branding p {
  color: #64748b;
  font-size: 14px;
  margin: 0;
}

.auth-illustration {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.illus-card {
  display: flex;
  align-items: center;
  gap: 16px;
  padding: 16px 20px;
  background: rgba(255,255,255,0.05);
  border: 1px solid rgba(255,255,255,0.08);
  border-radius: 12px;
}

.illus-icon {
  font-size: 24px;
  flex-shrink: 0;
}

.illus-text {
  font-size: 14px;
  color: #cbd5e1;
  line-height: 1.5;
}

/* Right Side - Form */
.auth-main {
  flex: 1;
  display: flex;
  align-items: center;
  justify-content: center;
  background: var(--bg-page);
  padding: 24px;
}

.auth-card {
  width: 400px;
}

.auth-header {
  margin-bottom: 32px;
}

.auth-header h1 {
  font-size: 28px;
  font-weight: 700;
  color: var(--text-primary);
  margin: 0 0 8px;
}

.auth-header p {
  font-size: 15px;
  color: var(--text-secondary);
  margin: 0;
}

.auth-form {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.form-group {
  display: flex;
  flex-direction: column;
  gap: 6px;
}

.form-group label {
  font-size: 14px;
  font-weight: 500;
  color: var(--text-primary);
}

.input-wrapper {
  display: flex;
  align-items: center;
  gap: 10px;
  padding: 0 14px;
  background: var(--bg-input);
  border: 1px solid var(--border);
  border-radius: 10px;
  transition: all 0.2s ease;
}

.input-wrapper:focus-within {
  border-color: var(--primary);
  box-shadow: 0 0 0 3px rgba(8,145,178,0.1);
}

.input-icon {
  flex-shrink: 0;
}

.input-wrapper input {
  flex: 1;
  height: 44px;
  border: none;
  background: transparent;
  font-size: 14px;
  color: var(--text-primary);
  outline: none;
}

.input-wrapper input::placeholder {
  color: var(--text-muted);
}

.form-hint {
  padding: 10px 14px;
  background: var(--primary-bg);
  border-radius: 8px;
  font-size: 12px;
  color: var(--primary);
  text-align: center;
}

.submit-btn {
  height: 48px;
  border: none;
  border-radius: 10px;
  background: var(--primary-gradient);
  color: white;
  font-size: 15px;
  font-weight: 600;
  cursor: pointer;
  transition: all 0.25s ease;
}

.submit-btn:hover:not(:disabled) {
  box-shadow: 0 4px 14px rgba(8,145,178,0.35);
  transform: translateY(-1px);
}

.submit-btn:disabled {
  opacity: 0.6;
  cursor: not-allowed;
}

/* Test Accounts */
.test-accounts {
  background: #f8fafc;
  border: 1px solid var(--border);
  border-radius: 10px;
  padding: 14px 16px;
}

.test-title {
  font-size: 12px;
  font-weight: 600;
  color: var(--text-muted);
  margin-bottom: 10px;
  letter-spacing: 0.3px;
}

.test-row {
  display: flex;
  align-items: center;
  gap: 8px;
  padding: 6px 0;
}

.test-row + .test-row {
  border-top: 1px solid var(--border-light);
  padding-top: 10px;
  margin-top: 2px;
}

.test-role {
  min-width: 52px;
}

.test-badge {
  display: inline-flex;
  padding: 1px 8px;
  border-radius: 4px;
  font-size: 11px;
  font-weight: 600;
}

.badge-user {
  background: #ecfeff;
  color: #0891b2;
}

.badge-admin {
  background: #fef3c7;
  color: #d97706;
}

.test-row code {
  font-family: 'SF Mono', 'Fira Code', 'Consolas', monospace;
  font-size: 13px;
  color: var(--text-primary);
  background: white;
  padding: 2px 8px;
  border-radius: 4px;
  border: 1px solid var(--border-light);
  letter-spacing: 0.5px;
}

.test-sep {
  color: var(--text-muted);
  font-size: 12px;
}

.auth-footer {
  margin-top: 24px;
  text-align: center;
  font-size: 14px;
  color: var(--text-secondary);
}

.auth-footer a {
  color: var(--primary);
  font-weight: 500;
  text-decoration: none;
}

.auth-footer a:hover {
  text-decoration: underline;
}

/* Responsive */
@media (max-width: 768px) {
  .auth-side { display: none; }
  .auth-card { width: 100%; max-width: 400px; }
}
</style>
