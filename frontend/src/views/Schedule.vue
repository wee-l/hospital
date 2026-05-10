<template>
  <div class="page">
    <div class="breadcrumb">
      <router-link to="/departments">科室列表</router-link>
      <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="#94a3b8" stroke-width="2"><polyline points="9 18 15 12 9 6"/></svg>
      <router-link :to="`/departments/${doctor?.departmentId || 0}/doctors`">医生列表</router-link>
      <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="#94a3b8" stroke-width="2"><polyline points="9 18 15 12 9 6"/></svg>
      <span>选择号源</span>
    </div>

    <!-- Doctor Info Card -->
    <div v-if="doctor" class="doctor-profile glass-card">
      <div class="profile-avatar">{{ doctor.name?.charAt(0) || '医' }}</div>
      <div class="profile-info">
        <div class="profile-head">
          <h2>{{ doctor.name }}</h2>
          <span class="chip chip-primary">{{ doctor.title }}</span>
        </div>
        <p class="profile-specialty">
          <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="#0891b2" stroke-width="2"><circle cx="12" cy="12" r="10"/><line x1="12" y1="8" x2="12" y2="16"/><line x1="8" y1="12" x2="16" y2="12"/></svg>
          专长：{{ doctor.specialty }}
        </p>
        <p v-if="doctor.intro" class="profile-intro">{{ doctor.intro }}</p>
      </div>
    </div>

    <!-- Schedule -->
    <div class="schedule-section">
      <h3 class="section-title">
        <svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><rect x="3" y="4" width="18" height="18" rx="2" ry="2"/><line x1="16" y1="2" x2="16" y2="6"/><line x1="8" y1="2" x2="8" y2="6"/><line x1="3" y1="10" x2="21" y2="10"/></svg>
        未来 7 天排班
      </h3>
      <div class="schedule-table">
        <!-- Header Row -->
        <div class="sched-row sched-header">
          <div class="sched-cell time-label">时段</div>
          <div v-for="d in dates" :key="d" class="sched-cell date-header">
            <span class="date-num">{{ formatDateNum(d) }}</span>
            <span class="date-day">{{ formatDay(d) }}</span>
          </div>
        </div>
        <!-- AM Row -->
        <div class="sched-row">
          <div class="sched-cell time-label">
            <span class="am-pm">上午</span>
            <span class="time-range">08:00-12:00</span>
          </div>
          <div
            v-for="d in dates" :key="'am-'+d"
            class="sched-cell"
            :class="cellClass(getCell(d, 'AM'))"
            @click="onSelect(getCell(d, 'AM'))"
          >
            <template v-if="getCell(d, 'AM')">
              <div class="slot-status">{{ cellStatus(getCell(d, 'AM')!) }}</div>
              <div class="slot-remain">{{ cellRemain(getCell(d, 'AM')!) }}</div>
            </template>
            <div v-else class="slot-na">-</div>
          </div>
        </div>
        <!-- PM Row -->
        <div class="sched-row">
          <div class="sched-cell time-label">
            <span class="am-pm">下午</span>
            <span class="time-range">14:00-18:00</span>
          </div>
          <div
            v-for="d in dates" :key="'pm-'+d"
            class="sched-cell"
            :class="cellClass(getCell(d, 'PM'))"
            @click="onSelect(getCell(d, 'PM'))"
          >
            <template v-if="getCell(d, 'PM')">
              <div class="slot-status">{{ cellStatus(getCell(d, 'PM')!) }}</div>
              <div class="slot-remain">{{ cellRemain(getCell(d, 'PM')!) }}</div>
            </template>
            <div v-else class="slot-na">-</div>
          </div>
        </div>
      </div>
      <p class="schedule-tip">点击可预约的时段即可进入预约页面</p>
    </div>

    <!-- Legend -->
    <div class="legend-row">
      <div class="legend-item">
        <span class="legend-dot available"></span>
        <span>可预约</span>
      </div>
      <div class="legend-item">
        <span class="legend-dot full"></span>
        <span>已约满</span>
      </div>
      <div class="legend-item">
        <span class="legend-dot stopped"></span>
        <span>停诊 / 无排班</span>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { computed, onMounted, ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { doctorApi, scheduleApi } from '@/api'
import type { Doctor, ScheduleVO } from '@/types'

const route = useRoute()
const router = useRouter()
const doctor = ref<Doctor>()
const list = ref<ScheduleVO[]>([])

const dates = computed(() =>
  Array.from(new Set(list.value.map(s => s.scheduleDate))).sort()
)

const getCell = (date: string, slot: 'AM' | 'PM') =>
  list.value.find(s => s.scheduleDate === date && s.timeSlot === slot)

const cellClass = (s?: ScheduleVO) => {
  if (!s) return 'cell-na'
  if (s.status === 'STOPPED') return 'cell-stopped'
  if (s.status === 'FULL' || s.remaining <= 0) return 'cell-full'
  return 'cell-avail'
}

const cellStatus = (s: ScheduleVO) => {
  if (s.status === 'STOPPED') return '停诊'
  if (s.remaining <= 0 || s.status === 'FULL') return '已约满'
  return '可预约'
}

const cellRemain = (s: ScheduleVO) => {
  if (s.status === 'STOPPED' || s.remaining <= 0 || s.status === 'FULL') return ''
  return `余 ${s.remaining} 号`
}

const formatDateNum = (d: string) => {
  const date = new Date(d)
  return `${date.getMonth() + 1}/${date.getDate()}`
}

const formatDay = (d: string) => {
  const week = ['周日', '周一', '周二', '周三', '周四', '周五', '周六']
  return week[new Date(d).getDay()]
}

const onSelect = (s?: ScheduleVO) => {
  if (!s) return ElMessage.info('该时段无排班')
  if (s.status === 'STOPPED') return ElMessage.info('该时段已停诊')
  if (s.remaining <= 0 || s.status === 'FULL') return ElMessage.info('该时段已约满')
  router.push({ path: `/booking/${s.id}`, query: { doctorId: s.doctorId } })
}

const load = async () => {
  const id = Number(route.params.id)
  try {
    doctor.value = (await doctorApi.detail(id)) as any
  } catch {}
  list.value = (await scheduleApi.byDoctor(id)) as any
}

onMounted(load)
</script>

<style scoped>
.breadcrumb {
  display: flex;
  align-items: center;
  gap: 8px;
  margin-bottom: 20px;
  font-size: 13px;
}

.breadcrumb a {
  color: var(--text-muted);
  text-decoration: none;
}

.breadcrumb a:hover {
  color: var(--primary);
}

.breadcrumb span {
  color: var(--text-secondary);
}

/* Doctor Profile */
.doctor-profile {
  display: flex;
  gap: 20px;
  padding: 24px;
  margin-bottom: 24px;
}

.profile-avatar {
  width: 64px;
  height: 64px;
  border-radius: 16px;
  background: var(--primary-gradient);
  color: white;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 24px;
  font-weight: 700;
  flex-shrink: 0;
}

.profile-info {
  flex: 1;
}

.profile-head {
  display: flex;
  align-items: center;
  gap: 10px;
  margin-bottom: 8px;
}

.profile-head h2 {
  font-size: 20px;
  font-weight: 600;
  color: var(--text-primary);
  margin: 0;
}

.profile-specialty {
  display: flex;
  align-items: center;
  gap: 6px;
  font-size: 14px;
  color: var(--text-secondary);
  margin: 0 0 4px;
}

.profile-intro {
  font-size: 13px;
  color: var(--text-muted);
  margin: 0;
  line-height: 1.5;
}

/* Schedule Table */
.schedule-section {
  margin-bottom: 16px;
}

.schedule-table {
  background: var(--bg-card);
  border-radius: var(--radius-lg);
  border: 1px solid var(--border-light);
  overflow: hidden;
}

.sched-row {
  display: grid;
  grid-template-columns: 90px repeat(7, 1fr);
}

.sched-row + .sched-row {
  border-top: 1px solid var(--border-light);
}

.sched-cell {
  padding: 12px 6px;
  text-align: center;
  min-height: 64px;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  gap: 2px;
  font-size: 13px;
}

.sched-cell + .sched-cell {
  border-left: 1px solid var(--border-light);
}

.sched-header .sched-cell {
  background: var(--bg-alt);
  color: var(--text-secondary);
  font-weight: 500;
  min-height: 56px;
}

.time-label {
  background: var(--bg-alt) !important;
  gap: 4px;
}

.am-pm {
  font-size: 14px;
  font-weight: 600;
  color: var(--text-primary);
}

.time-range {
  font-size: 11px;
  color: var(--text-muted);
  font-weight: 400;
}

.date-header {
  gap: 2px;
}

.date-num {
  font-size: 15px;
  font-weight: 600;
  color: var(--text-primary);
}

.date-day {
  font-size: 12px;
  color: var(--text-muted);
}

/* Cell States */
.cell-avail {
  background: #f0fdf4;
  cursor: pointer;
  transition: all 0.2s ease;
}

.cell-avail:hover {
  background: #dcfce7;
  box-shadow: inset 0 0 0 2px var(--success);
}

.cell-full {
  background: #fef2f2;
  cursor: not-allowed;
}

.cell-stopped, .cell-na {
  background: var(--bg-alt);
  cursor: not-allowed;
  color: var(--text-muted);
}

.slot-status {
  font-size: 13px;
  font-weight: 500;
}

.cell-avail .slot-status {
  color: var(--success);
}

.cell-full .slot-status {
  color: var(--danger);
}

.cell-stopped .slot-status {
  color: var(--text-muted);
}

.slot-remain {
  font-size: 11px;
  color: var(--text-secondary);
}

.cell-avail .slot-remain {
  color: var(--success);
  font-weight: 500;
}

.slot-na {
  color: var(--text-muted);
  font-size: 14px;
}

.schedule-tip {
  font-size: 13px;
  color: var(--text-muted);
  margin: 12px 0 0;
  text-align: center;
}

/* Legend */
.legend-row {
  display: flex;
  gap: 20px;
  justify-content: center;
}

.legend-item {
  display: flex;
  align-items: center;
  gap: 6px;
  font-size: 12px;
  color: var(--text-secondary);
}

.legend-dot {
  width: 10px;
  height: 10px;
  border-radius: 3px;
}

.legend-dot.available { background: #dcfce7; }
.legend-dot.full { background: #fecaca; }
.legend-dot.stopped { background: #e2e8f0; }

/* Responsive */
@media (max-width: 768px) {
  .sched-row {
    grid-template-columns: 70px repeat(7, 1fr);
  }
  .sched-cell {
    padding: 8px 3px;
    font-size: 11px;
    min-height: 52px;
  }
  .date-num { font-size: 12px; }
}
</style>
