<template>
  <div class="success-page">
    <div class="success-card glass-card fade-in">
      <!-- Success Icon -->
      <div class="success-icon-wrapper">
        <div class="success-icon-bg">
          <svg width="40" height="40" viewBox="0 0 24 24" fill="none" stroke="white" stroke-width="3" stroke-linecap="round" stroke-linejoin="round"><polyline points="20 6 9 17 4 12"/></svg>
        </div>
      </div>

      <h1 class="success-title">预约成功</h1>
      <p class="success-subtitle">请记录您的预约信息，按时就诊</p>

      <!-- Appointment Details -->
      <div v-if="data" class="detail-card">
        <div class="detail-header">
          <span class="detail-label">预约号</span>
          <span class="detail-highlight">{{ data.appointmentNo }}</span>
        </div>

        <div class="detail-divider"></div>

        <div class="detail-row">
          <span class="detail-label">就诊人</span>
          <span class="detail-value">{{ data.patientName }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">科室</span>
          <span class="detail-value">{{ data.departmentName }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">医生</span>
          <span class="detail-value">{{ data.doctorName }}
            <span class="chip chip-primary" style="margin-left: 6px;">{{ data.doctorTitle }}</span>
          </span>
        </div>
        <div class="detail-row">
          <span class="detail-label">就诊日期</span>
          <span class="detail-value">{{ data.scheduleDate }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">就诊时段</span>
          <span class="detail-value chip chip-primary">{{ data.timeSlot === 'AM' ? '上午 08:00-12:00' : '下午 14:00-18:00' }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">通知状态</span>
          <span class="detail-value">
            <span class="chip" :class="data.notifyStatus === 'SENT' ? 'chip-success' : 'chip-muted'">
              {{ data.notifyStatus === 'SENT' ? '已发送' : '未发送' }}
            </span>
          </span>
        </div>
      </div>

      <!-- Notice -->
      <div class="success-notice">
        <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="#0891b2" stroke-width="2"><circle cx="12" cy="12" r="10"/><line x1="12" y1="16" x2="12" y2="12"/><line x1="12" y1="8" x2="12.01" y2="8"/></svg>
        <span>请提前 15 分钟到达医院，预约后 30 分钟内可免费取消</span>
      </div>

      <!-- Actions -->
      <div class="success-actions">
        <button class="btn-outline" @click="$router.push('/appointments')">
          <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><rect x="3" y="4" width="18" height="18" rx="2" ry="2"/><line x1="16" y1="2" x2="16" y2="6"/><line x1="8" y1="2" x2="8" y2="6"/><line x1="3" y1="10" x2="21" y2="10"/></svg>
          查看我的预约
        </button>
        <button class="btn-primary" @click="$router.push('/departments')">
          <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.5"><circle cx="12" cy="12" r="10"/><line x1="12" y1="8" x2="12" y2="16"/><line x1="8" y1="12" x2="16" y2="12"/></svg>
          继续挂号
        </button>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { useRoute } from 'vue-router'
import { appointmentApi } from '@/api'
import type { AppointmentVO } from '@/types'

const route = useRoute()
const data = ref<AppointmentVO>()

onMounted(async () => {
  try {
    data.value = (await appointmentApi.detail(Number(route.params.id))) as any
  } catch {}
})
</script>

<style scoped>
.success-page {
  min-height: calc(100vh - 60px);
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 24px;
}

.success-card {
  width: 520px;
  padding: 40px 36px;
  text-align: center;
}

.success-icon-wrapper {
  margin-bottom: 20px;
}

.success-icon-bg {
  width: 72px;
  height: 72px;
  border-radius: 50%;
  background: linear-gradient(135deg, #22c55e, #16a34a);
  display: flex;
  align-items: center;
  justify-content: center;
  margin: 0 auto;
  box-shadow: 0 4px 16px rgba(34,197,94,0.3);
}

.success-title {
  font-size: 26px;
  font-weight: 700;
  color: var(--text-primary);
  margin: 0 0 6px;
}

.success-subtitle {
  font-size: 15px;
  color: var(--text-secondary);
  margin: 0 0 28px;
}

/* Detail Card */
.detail-card {
  background: var(--bg-alt);
  border-radius: 12px;
  padding: 20px;
  text-align: left;
  margin-bottom: 20px;
}

.detail-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 4px;
}

.detail-highlight {
  font-size: 20px;
  font-weight: 700;
  color: var(--primary);
  letter-spacing: 1px;
  font-family: 'SF Mono', 'Fira Code', monospace;
}

.detail-divider {
  height: 1px;
  background: var(--border);
  margin: 12px 0;
}

.detail-row {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 8px 0;
}

.detail-row + .detail-row {
  border-top: 1px solid var(--border-light);
}

.detail-label {
  font-size: 13px;
  color: var(--text-muted);
}

.detail-value {
  font-size: 14px;
  color: var(--text-primary);
  font-weight: 500;
  display: flex;
  align-items: center;
}

/* Notice */
.success-notice {
  display: flex;
  align-items: center;
  gap: 8px;
  padding: 12px 16px;
  background: var(--primary-bg);
  border-radius: 8px;
  font-size: 13px;
  color: var(--primary);
  text-align: left;
  margin-bottom: 28px;
}

/* Actions */
.success-actions {
  display: flex;
  gap: 12px;
  justify-content: center;
}

.btn-outline {
  display: inline-flex;
  align-items: center;
  gap: 6px;
  padding: 11px 22px;
  border: 1px solid var(--border);
  border-radius: 10px;
  background: white;
  color: var(--text-secondary);
  font-size: 14px;
  font-weight: 500;
  cursor: pointer;
  transition: all 0.2s;
}

.btn-outline:hover {
  border-color: var(--primary);
  color: var(--primary);
  background: var(--primary-bg);
}

.btn-primary {
  display: inline-flex;
  align-items: center;
  gap: 6px;
  padding: 11px 22px;
  border: none;
  border-radius: 10px;
  background: var(--primary-gradient);
  color: white;
  font-size: 14px;
  font-weight: 600;
  cursor: pointer;
  transition: all 0.25s;
  box-shadow: 0 2px 8px rgba(8,145,178,0.25);
}

.btn-primary:hover {
  transform: translateY(-1px);
  box-shadow: 0 4px 14px rgba(8,145,178,0.35);
}
</style>
