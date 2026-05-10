<template>
  <div class="page page-wide">
    <div class="page-header">
      <h1 class="page-title">管理后台</h1>
    </div>

    <!-- Tab Navigation -->
    <div class="admin-tabs">
      <button class="admin-tab" :class="{ active: tab === 'stats' }" @click="tab = 'stats'">
        <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><line x1="18" y1="20" x2="18" y2="10"/><line x1="12" y1="20" x2="12" y2="4"/><line x1="6" y1="20" x2="6" y2="14"/></svg>
        数据统计
      </button>
      <button class="admin-tab" :class="{ active: tab === 'schedule' }" @click="tab = 'schedule'">
        <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><rect x="3" y="4" width="18" height="18" rx="2" ry="2"/><line x1="16" y1="2" x2="16" y2="6"/><line x1="8" y1="2" x2="8" y2="6"/><line x1="3" y1="10" x2="21" y2="10"/></svg>
        排班管理
      </button>
    </div>

    <!-- Stats Tab -->
    <div v-if="tab === 'stats'" class="tab-content">
      <!-- Daily Stats -->
      <div class="stats-grid">
        <div class="stat-card glass-card fade-in">
          <div class="stat-header">
            <span class="stat-title">每日预约量</span>
            <div class="stat-date-picker">
              <input v-model="date" type="date" @change="loadDaily" />
            </div>
          </div>
          <div class="stat-body">
            <div class="stat-number">{{ daily?.count ?? 0 }}</div>
            <div class="stat-label">单</div>
          </div>
          <div class="stat-footer">{{ date }} 预约总数</div>
        </div>

        <div class="stat-card glass-card fade-in fade-in-delay-1">
          <div class="stat-header">
            <span class="stat-title">总预约数量</span>
          </div>
          <div class="stat-body">
            <div class="stat-number">{{ totalCount }}</div>
            <div class="stat-label">单</div>
          </div>
          <div class="stat-footer">所有预约累计</div>
        </div>

        <div class="stat-card glass-card fade-in fade-in-delay-2">
          <div class="stat-header">
            <span class="stat-title">活跃科室</span>
          </div>
          <div class="stat-body">
            <div class="stat-number">{{ deptStats.length }}</div>
            <div class="stat-label">个</div>
          </div>
          <div class="stat-footer">有预约记录的科室数</div>
        </div>
      </div>

      <!-- Dept Ranking -->
      <div class="glass-card" style="margin-top: 20px; padding: 24px;">
        <div class="section-title">
          <svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M6 9H4.5a2.5 2.5 0 0 1 0-5C7 4 7 7 7 7"/><path d="M18 9h1.5a2.5 2.5 0 0 0 0-5C17 4 17 7 17 7"/><path d="M4 22h16"/><path d="M10 22V12h4v10"/></svg>
          科室预约量排行
        </div>
        <div class="rank-list">
          <div
            v-for="(s, idx) in deptStats"
            :key="s.departmentName"
            class="rank-item"
          >
            <div class="rank-num" :class="`rank-${idx + 1}`">{{ idx + 1 }}</div>
            <div class="rank-bar-wrapper">
              <div class="rank-bar-fill" :style="{ width: barWidth(s.count) + '%' }"></div>
              <span class="rank-name">{{ s.departmentName }}</span>
            </div>
            <div class="rank-count">{{ s.count }} 单</div>
          </div>
        </div>
        <div v-if="!deptStats.length" class="empty-rank">
          <p style="color: var(--text-muted); margin: 0;">暂无数据</p>
        </div>
      </div>
    </div>

    <!-- Schedule Tab -->
    <div v-if="tab === 'schedule'" class="tab-content">
      <!-- Create Schedule -->
      <div class="glass-card" style="padding: 24px; margin-bottom: 20px;">
        <div class="section-title">
          <svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="3"/><path d="M19.4 15a1.65 1.65 0 0 0 .33 1.82l.06.06a2 2 0 0 1 0 2.83 2 2 0 0 1-2.83 0l-.06-.06a1.65 1.65 0 0 0-1.82-.33 1.65 1.65 0 0 0-1 1.51V21a2 2 0 0 1-2 2 2 2 0 0 1-2-2v-.09A1.65 1.65 0 0 0 9 19.4a1.65 1.65 0 0 0-1.82.33l-.06.06a2 2 0 0 1-2.83 0 2 2 0 0 1 0-2.83l.06-.06A1.65 1.65 0 0 0 4.68 15a1.65 1.65 0 0 0-1.51-1H3a2 2 0 0 1-2-2 2 2 0 0 1 2-2h.09A1.65 1.65 0 0 0 4.6 9a1.65 1.65 0 0 0-.33-1.82l-.06-.06a2 2 0 0 1 0-2.83 2 2 0 0 1 2.83 0l.06.06A1.65 1.65 0 0 0 9 4.68a1.65 1.65 0 0 0 1-1.51V3a2 2 0 0 1 2-2 2 2 0 0 1 2 2v.09a1.65 1.65 0 0 0 1 1.51 1.65 1.65 0 0 0 1.82-.33l.06-.06a2 2 0 0 1 2.83 0 2 2 0 0 1 0 2.83l-.06.06A1.65 1.65 0 0 0 19.4 9a1.65 1.65 0 0 0 1.51 1H21a2 2 0 0 1 2 2 2 2 0 0 1-2 2h-.09a1.65 1.65 0 0 0-1.51 1z"/></svg>
          设置医生号源
        </div>
        <div class="schedule-form">
          <div class="form-row-4">
            <div class="form-group">
              <label>医生</label>
              <select v-model="form.doctorId" class="form-select">
                <option :value="undefined" disabled>选择医生</option>
                <option v-for="d in doctors" :key="d.id" :value="d.id">{{ d.name }}</option>
              </select>
            </div>
            <div class="form-group">
              <label>日期</label>
              <input v-model="form.scheduleDate" type="date" class="form-select" />
            </div>
            <div class="form-group">
              <label>时段</label>
              <select v-model="form.timeSlot" class="form-select">
                <option value="AM">上午 08:00-12:00</option>
                <option value="PM">下午 14:00-18:00</option>
              </select>
            </div>
            <div class="form-group">
              <label>号源数</label>
              <input v-model.number="form.totalCount" type="number" min="0" max="100" class="form-select" />
            </div>
          </div>
          <div class="form-row-4" style="margin-top: 12px;">
            <div class="form-group">
              <label>状态</label>
              <select v-model="form.status" class="form-select">
                <option value="AVAILABLE">可预约</option>
                <option value="STOPPED">停诊</option>
              </select>
            </div>
            <div class="form-group" style="justify-content: flex-end;">
              <button class="save-schedule-btn" @click="saveSchedule">
                <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.5"><polyline points="20 6 9 17 4 12"/></svg>
                保存号源
              </button>
            </div>
          </div>
        </div>
      </div>

      <!-- Doctor Schedule List -->
      <div v-if="form.doctorId" class="glass-card" style="padding: 24px;">
        <div class="section-title">
          <svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><rect x="3" y="4" width="18" height="18" rx="2" ry="2"/><line x1="16" y1="2" x2="16" y2="6"/><line x1="8" y1="2" x2="8" y2="6"/></svg>
          该医生号源列表
        </div>
        <div class="table-wrapper">
          <table class="schedule-table">
            <thead>
              <tr>
                <th>日期</th>
                <th>时段</th>
                <th>总号源</th>
                <th>已预约</th>
                <th>剩余</th>
                <th>状态</th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="s in docSchedules" :key="s.id">
                <td>{{ s.scheduleDate }}</td>
                <td>{{ s.timeSlot === 'AM' ? '上午' : '下午' }}</td>
                <td>{{ s.totalCount }}</td>
                <td>{{ s.bookedCount }}</td>
                <td>
                  <span :class="s.remaining > 0 ? 'remain-ok' : 'remain-empty'">
                    {{ s.remaining }}
                  </span>
                </td>
                <td>
                  <span class="chip" :class="s.status === 'AVAILABLE' ? 'chip-success' : 'chip-muted'">
                    {{ s.status === 'AVAILABLE' ? '可预约' : '停诊' }}
                  </span>
                </td>
              </tr>
            </tbody>
          </table>
        </div>
        <div v-if="!docSchedules.length" style="text-align: center; padding: 24px; color: var(--text-muted);">
          暂无排班数据
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { onMounted, reactive, ref, watch } from 'vue'
import { ElMessage } from 'element-plus'
import { adminApi, departmentApi, doctorApi, scheduleApi } from '@/api'

const tab = ref('stats')
const date = ref(new Date().toISOString().substring(0, 10))
const daily = ref<any>()
const deptStats = ref<any[]>([])
const totalCount = ref(0)

const doctors = ref<any[]>([])
const docSchedules = ref<any[]>([])
const form = reactive({
  doctorId: undefined as number | undefined,
  scheduleDate: new Date().toISOString().substring(0, 10),
  timeSlot: 'AM',
  totalCount: 12,
  status: 'AVAILABLE',
})

const barWidth = (count: number) => {
  const max = Math.max(...deptStats.value.map(s => s.count), 1)
  return (count / max) * 100
}

const loadDaily = async () => {
  try {
    daily.value = await adminApi.daily(date.value)
  } catch {}
}

const loadDept = async () => {
  try {
    deptStats.value = (await adminApi.deptStats()) as any
  } catch {}
}

const loadDoctors = async () => {
  try {
    const depts: any = await departmentApi.list()
    const all: any[] = []
    for (const d of depts) {
      const list: any = await doctorApi.listByDept(d.id)
      list.forEach((doc: any) => all.push({ ...doc, deptName: d.name }))
    }
    doctors.value = all
  } catch {}
}

const loadDocSchedules = async () => {
  if (!form.doctorId) return
  try {
    docSchedules.value = (await scheduleApi.byDoctor(form.doctorId)) as any
  } catch {}
}

watch(() => form.doctorId, loadDocSchedules)

const saveSchedule = async () => {
  if (!form.doctorId) return ElMessage.warning('请选择医生')
  try {
    await adminApi.upsertSchedule(form)
    ElMessage.success('号源保存成功')
    loadDocSchedules()
  } catch (e: any) {
    ElMessage.error(e?.message || '保存失败')
  }
}

onMounted(() => {
  loadDaily()
  loadDept()
  loadDoctors()
})
</script>

<style scoped>
.admin-tabs {
  display: flex;
  gap: 4px;
  background: var(--bg-alt);
  padding: 3px;
  border-radius: 10px;
  margin-bottom: 20px;
}

.admin-tab {
  flex: 1;
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 6px;
  padding: 10px 20px;
  border: none;
  border-radius: 8px;
  background: transparent;
  color: var(--text-secondary);
  font-size: 14px;
  font-weight: 500;
  cursor: pointer;
  transition: all 0.2s;
}

.admin-tab.active {
  background: white;
  color: var(--primary);
  box-shadow: 0 1px 3px rgba(0,0,0,0.08);
}

.admin-tab:hover:not(.active) {
  color: var(--text-primary);
}

/* Stats Grid */
.stats-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 16px;
}

.stat-card {
  padding: 24px;
}

.stat-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 16px;
}

.stat-title {
  font-size: 14px;
  font-weight: 500;
  color: var(--text-secondary);
}

.stat-date-picker input {
  border: 1px solid var(--border);
  border-radius: 6px;
  padding: 4px 8px;
  font-size: 12px;
  color: var(--text-secondary);
  background: var(--bg-input);
  outline: none;
}

.stat-body {
  display: flex;
  align-items: baseline;
  gap: 4px;
  margin-bottom: 8px;
}

.stat-number {
  font-size: 32px;
  font-weight: 700;
  color: var(--primary);
}

.stat-label {
  font-size: 16px;
  color: var(--text-muted);
}

.stat-footer {
  font-size: 12px;
  color: var(--text-muted);
}

/* Ranking */
.rank-list {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.rank-item {
  display: flex;
  align-items: center;
  gap: 12px;
}

.rank-num {
  width: 28px;
  height: 28px;
  border-radius: 8px;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 13px;
  font-weight: 600;
  background: var(--bg-alt);
  color: var(--text-muted);
  flex-shrink: 0;
}

.rank-1 { background: #fef3c7; color: #d97706; }
.rank-2 { background: #f1f5f9; color: #64748b; }
.rank-3 { background: #fef2f2; color: #dc2626; }

.rank-bar-wrapper {
  flex: 1;
  height: 28px;
  border-radius: 8px;
  background: var(--bg-alt);
  position: relative;
  overflow: hidden;
}

.rank-bar-fill {
  position: absolute;
  inset: 0;
  background: linear-gradient(90deg, var(--primary-bg), var(--primary-light));
  border-radius: 8px;
  opacity: 0.5;
  transition: width 0.5s ease;
}

.rank-name {
  position: absolute;
  left: 12px;
  top: 50%;
  transform: translateY(-50%);
  font-size: 13px;
  color: var(--text-primary);
  font-weight: 500;
}

.rank-count {
  font-size: 13px;
  color: var(--text-secondary);
  font-weight: 500;
  width: 60px;
  text-align: right;
}

.empty-rank {
  text-align: center;
  padding: 32px;
}

/* Schedule Form */
.schedule-form {
  display: flex;
  flex-direction: column;
}

.form-row-4 {
  display: grid;
  grid-template-columns: 1fr 1fr 1fr 1fr;
  gap: 16px;
}

.form-group {
  display: flex;
  flex-direction: column;
  gap: 6px;
}

.form-group label {
  font-size: 13px;
  font-weight: 500;
  color: var(--text-primary);
}

.form-select {
  height: 42px;
  padding: 0 12px;
  border: 1px solid var(--border);
  border-radius: 10px;
  background: var(--bg-input);
  font-size: 14px;
  color: var(--text-primary);
  outline: none;
  transition: all 0.2s;
}

.form-select:focus {
  border-color: var(--primary);
  box-shadow: 0 0 0 3px rgba(8,145,178,0.1);
}

.save-schedule-btn {
  display: inline-flex;
  align-items: center;
  gap: 6px;
  padding: 10px 24px;
  border: none;
  border-radius: 10px;
  background: var(--primary-gradient);
  color: white;
  font-size: 14px;
  font-weight: 500;
  cursor: pointer;
  transition: all 0.2s;
  height: 42px;
  margin-top: auto;
}

.save-schedule-btn:hover {
  box-shadow: 0 2px 8px rgba(8,145,178,0.3);
}

/* Table */
.table-wrapper {
  overflow-x: auto;
}

.schedule-table {
  width: 100%;
  border-collapse: collapse;
}

.schedule-table th,
.schedule-table td {
  text-align: left;
  padding: 10px 14px;
  font-size: 13px;
  border-bottom: 1px solid var(--border-light);
}

.schedule-table th {
  background: var(--bg-alt);
  color: var(--text-secondary);
  font-weight: 600;
}

.schedule-table td {
  color: var(--text-primary);
}

.remain-ok {
  color: var(--success);
  font-weight: 600;
}

.remain-empty {
  color: var(--danger);
  font-weight: 600;
}

/* Responsive */
@media (max-width: 768px) {
  .stats-grid { grid-template-columns: 1fr; }
  .form-row-4 { grid-template-columns: 1fr 1fr; }
}
</style>
