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
          <h1>创建账号</h1>
          <p>注册后即可享受在线挂号服务</p>
        </div>
        <form class="auth-form" @submit.prevent="onSubmit">
          <div class="form-group">
            <label>昵称</label>
            <div class="input-wrapper">
              <svg class="input-icon" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="#94a3b8" stroke-width="2"><path d="M20 21v-2a4 4 0 0 0-4-4H8a4 4 0 0 0-4 4v2"/><circle cx="12" cy="7" r="4"/></svg>
              <input v-model="form.nickname" type="text" placeholder="请输入昵称（选填）" />
            </div>
          </div>
          <div class="form-row">
            <div class="form-group">
              <label>手机号</label>
              <div class="input-wrapper">
                <svg class="input-icon" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="#94a3b8" stroke-width="2"><rect x="5" y="2" width="14" height="20" rx="2"/><line x1="12" y1="18" x2="12.01" y2="18"/></svg>
                <input v-model="form.phone" type="text" placeholder="手机号" />
              </div>
            </div>
            <div class="form-group">
              <label>邮箱</label>
              <div class="input-wrapper">
                <svg class="input-icon" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="#94a3b8" stroke-width="2"><path d="M4 4h16c1.1 0 2 .9 2 2v12c0 1.1-.9 2-2 2H4c-1.1 0-2-.9-2-2V6c0-1.1.9-2 2-2z"/><polyline points="22,6 12,13 2,6"/></svg>
                <input v-model="form.email" type="email" placeholder="邮箱" />
              </div>
            </div>
          </div>
          <div class="form-group">
            <label>密码</label>
            <div class="input-wrapper">
              <svg class="input-icon" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="#94a3b8" stroke-width="2"><rect x="3" y="11" width="18" height="11" rx="2" ry="2"/><path d="M7 11V7a5 5 0 0 1 10 0v4"/></svg>
              <input v-model="form.password" type="password" placeholder="请设置登录密码" />
            </div>
          </div>
          <div class="form-hint">
            <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="10"/><line x1="12" y1="16" x2="12" y2="12"/><line x1="12" y1="8" x2="12.01" y2="8"/></svg>
            手机号或邮箱至少填写一项即可注册
          </div>
          <button type="submit" class="submit-btn" :disabled="loading">
            <span v-if="!loading">注册</span>
            <span v-else>注册中...</span>
          </button>
        </form>
        <div class="auth-footer">
          已有账号？<router-link to="/login">立即登录</router-link>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { reactive, ref } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { authApi } from '@/api'
import { useUserStore } from '@/stores/user'

const router = useRouter()
const userStore = useUserStore()
const form = reactive({ nickname: '', phone: '', email: '', password: '' })
const loading = ref(false)

const onSubmit = async () => {
  if (!form.password || (!form.phone && !form.email)) {
    ElMessage.warning('请填写手机号或邮箱以及密码')
    return
  }
  loading.value = true
  try {
    const data: any = await authApi.register(form)
    userStore.setLogin(data)
    ElMessage.success('注册成功')
    router.push('/')
  } catch (e: any) {
    ElMessage.error(e?.message || '注册失败，请重试')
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

.auth-main {
  flex: 1;
  display: flex;
  align-items: center;
  justify-content: center;
  background: var(--bg-page);
  padding: 24px;
}

.auth-card {
  width: 460px;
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

.form-row {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 16px;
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
  display: flex;
  align-items: center;
  gap: 6px;
  padding: 10px 14px;
  background: var(--primary-bg);
  border-radius: 8px;
  font-size: 12px;
  color: var(--primary);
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

@media (max-width: 768px) {
  .auth-side { display: none; }
  .auth-card { width: 100%; max-width: 400px; }
  .form-row { grid-template-columns: 1fr; }
}
</style>
