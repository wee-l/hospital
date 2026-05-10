<template>
  <div class="page page-wide">
    <div class="page-header">
      <h1 class="page-title">我的预约</h1>
      <div class="tab-row">
        <button
          v-for="t in tabs" :key="t.key"
          class="tab-btn"
          :class="{ active: activeTab === t.key }"
          @click="activeTab = t.key; filterList()"
        >
          {{ t.label }}
        </button>
      </div>
    </div>

    <div v-if="filteredList.length" class="appointment-list">
      <div
        v-for="(a, idx) in filteredList"
        :key="a.id"
        class="appt-card glass-card fade-in"
        :class="`fade-in-delay-${(idx % 4) + 1}`"
      >
        <div class="appt-main">
          <div class="appt-left">
            <div class="appt-status-badge" :class="statusClass(a.status)">
              {{ statusText(a.status) }}
            </div>
            <div class="appt-info">
              <div class="appt-header">
                <span class="appt-no">#{{ a.appointmentNo }}</span>
                <span class="appt-date">{{ a.scheduleDate }}</span>
              </div>
              <div class="appt-details">
                <div class="appt-detail-item">
                  <span class="appt-detail-label">就诊人</span>
                  <span class="appt-detail-value">{{ a.patientName }}</span>
                </div>
                <div class="appt-detail-item">
                  <span class="appt-detail-label">科室</span>
                  <span class="appt-detail-value">{{ a.departmentName }}</span>
                </div>
                <div class="appt-detail-item">
                  <span class="appt-detail-label">医生</span>
                  <span class="appt-detail-value">{{ a.doctorName }}
                    <span class="chip chip-primary" style="margin-left: 4px;">{{ a.doctorTitle }}</span>
                  </span>
                </div>
                <div class="appt-detail-item">
                  <span class="appt-detail-label">时段</span>
                  <span class="appt-detail-value">{{ a.timeSlot === 'AM' ? '上午' : '下午' }}</span>
                </div>
              </div>
            </div>
          </div>
          <div class="appt-action">
            <button v-if="a.cancellable" class="cancel-btn" @click="handleCancel(a.id)">
              <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><line x1="18" y1="6" x2="6" y2="18"/><line x1="6" y1="6" x2="18" y2="18"/></svg>
              取消预约
            </button>
            <span v-else class="no-cancel">不可取消</span>
          </div>
        </div>
      </div>
    </div>

    <div v-else class="empty-state">
      <div class="empty-icon">
        <svg width="64" height="64" viewBox="0 0 24 24" fill="none" stroke="#94a3b8" stroke-width="1.5" stroke-linecap="round" stroke-linejoin="round"><rect x="3" y="4" width="18" height="18" rx="2" ry="2"/><line x1="16" y1="2" x2="16" y2="6"/><line x1="8" y1="2" x2="8" y2="6"/><line x1="3" y1="10" x2="21" y2="10"/></svg>
      </div>
      <p class="empty-text">暂无预约记录</p>
      <button class="doctor-btn" @click="$router.push('/departments')">去挂号</button>
    </div>
  </div>
</template>

<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { appointmentApi } from '@/api'
import type { AppointmentVO } from '@/types'

const list = ref<AppointmentVO[]>([])
const filteredList = ref<AppointmentVO[]>([])
const activeTab = ref('all')

const tabs = [
  { key: 'all', label: '全部' },
  { key: 'PENDING', label: '待就诊' },
  { key: 'CANCELLED', label: '已取消' },
  { key: 'COMPLETED', label: '已完成' },
]

const statusText = (s: string) => {
  switch (s) {
    case 'PENDING': return '待就诊'
    case 'CANCELLED': return '已取消'
    case 'COMPLETED': return '已完成'
    default: return s
  }
}

const statusClass = (s: string) => {
  switch (s) {
    case 'PENDING': return 'status-pending'
    case 'CANCELLED': return 'status-cancelled'
    case 'COMPLETED': return 'status-completed'
    default: return ''
  }
}

const filterList = () => {
  if (activeTab.value === 'all') {
    filteredList.value = [...list.value]
  } else {
    filteredList.value = list.value.filter(a => a.status === activeTab.value)
  }
}

const handleCancel = (id: number) => {
  ElMessageBox.confirm('确定取消此预约吗？取消后不可恢复。', '取消预约', {
    confirmButtonText: '确定取消',
    cancelButtonText: '暂不取消',
    type: 'warning',
  }).then(async () => {
    try {
      await appointmentApi.cancel(id)
      ElMessage.success('预约已取消')
      list.value = (await appointmentApi.mine()) as any
      filterList()
    } catch (e: any) {
      ElMessage.error(e?.message || '取消失败')
    }
  }).catch(() => {})
}

const load = async () => {
  list.value = (await appointmentApi.mine()) as any
  filterList()
}

onMounted(load)
</script>

<style scoped>
.tab-row {
  display: flex;
  gap: 4px;
  background: var(--bg-alt);
  padding: 3px;
  border-radius: 10px;
}

.tab-btn {
  padding: 7px 16px;
  border: none;
  border-radius: 8px;
  background: transparent;
  color: var(--text-secondary);
  font-size: 13px;
  font-weight: 500;
  cursor: pointer;
  transition: all 0.2s;
}

.tab-btn.active {
  background: white;
  color: var(--primary);
  box-shadow: 0 1px 3px rgba(0,0,0,0.08);
}

.tab-btn:hover:not(.active) {
  color: var(--text-primary);
}

.appointment-list {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.appt-card {
  padding: 20px 24px;
}

.appt-main {
  display: flex;
  justify-content: space-between;
  gap: 20px;
}

.appt-left {
  display: flex;
  gap: 16px;
  flex: 1;
  min-width: 0;
}

.appt-status-badge {
  width: 72px;
  height: 72px;
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 13px;
  font-weight: 600;
  flex-shrink: 0;
}

.status-pending {
  background: #fefce8;
  color: #ca8a04;
}

.status-cancelled {
  background: var(--bg-alt);
  color: var(--text-muted);
}

.status-completed {
  background: #f0fdf4;
  color: var(--success);
}

.appt-info {
  flex: 1;
  min-width: 0;
}

.appt-header {
  display: flex;
  align-items: center;
  gap: 12px;
  margin-bottom: 12px;
}

.appt-no {
  font-family: 'SF Mono', 'Fira Code', monospace;
  font-size: 15px;
  font-weight: 600;
  color: var(--text-primary);
}

.appt-date {
  font-size: 13px;
  color: var(--text-secondary);
}

.appt-details {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 6px 20px;
}

.appt-detail-item {
  display: flex;
  gap: 6px;
  font-size: 13px;
}

.appt-detail-label {
  color: var(--text-muted);
  white-space: nowrap;
}

.appt-detail-value {
  color: var(--text-secondary);
  display: flex;
  align-items: center;
}

.appt-action {
  display: flex;
  align-items: center;
  flex-shrink: 0;
}

.cancel-btn {
  display: inline-flex;
  align-items: center;
  gap: 4px;
  padding: 8px 16px;
  border: 1px solid var(--danger);
  background: transparent;
  color: var(--danger);
  border-radius: 8px;
  font-size: 13px;
  cursor: pointer;
  transition: all 0.2s;
}

.cancel-btn:hover {
  background: var(--danger);
  color: white;
}

.no-cancel {
  font-size: 12px;
  color: var(--text-muted);
}

.empty-state {
  text-align: center;
  padding: 80px 20px;
}

.empty-icon {
  margin-bottom: 16px;
}

.empty-text {
  color: var(--text-muted);
  font-size: 15px;
  margin: 0 0 20px;
}

.doctor-btn {
  padding: 10px 22px;
  border: 1px solid var(--primary);
  background: transparent;
  color: var(--primary);
  border-radius: 10px;
  font-size: 14px;
  font-weight: 500;
  cursor: pointer;
  transition: all 0.2s;
}

.doctor-btn:hover {
  background: var(--primary);
  color: white;
}

@media (max-width: 768px) {
  .appt-main {
    flex-direction: column;
  }
  .appt-details {
    grid-template-columns: 1fr;
  }
}
</style>
