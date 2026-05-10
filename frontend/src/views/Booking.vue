<template>
  <div class="page">
    <div class="breadcrumb">
      <router-link :to="`/doctors/${doctorId}/schedule`">选择号源</router-link>
      <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="#94a3b8" stroke-width="2"><polyline points="9 18 15 12 9 6"/></svg>
      <span>确认预约</span>
    </div>

    <h1 class="page-title" style="margin-bottom: 24px">确认预约信息</h1>

    <!-- 就诊信息 -->
    <div v-if="schedule" class="glass-card booking-card fade-in">
      <div class="card-section">
        <div class="section-title">
          <svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="10"/><line x1="12" y1="8" x2="12" y2="16"/><line x1="8" y1="12" x2="16" y2="12"/></svg>
          就诊信息
        </div>
        <div class="info-grid">
          <div class="info-item">
            <span class="info-label">医生</span>
            <span class="info-value">{{ schedule.doctorName }}</span>
          </div>
          <div class="info-item">
            <span class="info-label">职称</span>
            <span class="info-value">{{ schedule.doctorTitle }}</span>
          </div>
          <div class="info-item">
            <span class="info-label">就诊日期</span>
            <span class="info-value">{{ schedule.scheduleDate }}</span>
          </div>
          <div class="info-item">
            <span class="info-label">就诊时段</span>
            <span class="info-value chip chip-primary">{{ schedule.timeSlot === 'AM' ? '上午 08:00-12:00' : '下午 14:00-18:00' }}</span>
          </div>
          <div class="info-item">
            <span class="info-label">剩余号源</span>
            <span class="info-value" style="color: var(--success); font-weight: 600;">{{ schedule.remaining }} 个</span>
          </div>
        </div>
      </div>
    </div>

    <!-- 选择就诊人 -->
    <div class="glass-card booking-card fade-in fade-in-delay-1" style="margin-top: 16px">
      <div class="card-section">
        <div class="section-title">
          <svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M17 21v-2a4 4 0 0 0-4-4H5a4 4 0 0 0-4 4v2"/><circle cx="9" cy="7" r="4"/><path d="M23 21v-2a4 4 0 0 0-3-3.87"/><path d="M16 3.13a4 4 0 0 1 0 7.75"/></svg>
          选择就诊人
        </div>

        <div v-if="patients.length" class="patient-options">
          <div
            v-for="p in patients"
            :key="p.id"
            class="patient-option"
            :class="{ selected: patientId === p.id }"
            @click="patientId = p.id"
          >
            <div class="option-radio">
              <div v-if="patientId === p.id" class="radio-dot"></div>
            </div>
            <div class="option-info">
              <div class="option-name">{{ p.name }}
                <span class="chip chip-muted" style="margin-left: 6px;">{{ p.gender }}</span>
              </div>
              <div class="option-detail">{{ p.idCard }}</div>
            </div>
            <div class="option-phone">{{ p.phone }}</div>
          </div>
        </div>

        <div v-else class="empty-patients">
          <div class="empty-patients-icon">👤</div>
          <p>尚未添加就诊人，请先添加</p>
          <button class="doctor-btn" @click="$router.push('/patients')">去添加就诊人</button>
        </div>
      </div>
    </div>

    <!-- 注意事项 -->
    <div class="glass-card booking-card fade-in fade-in-delay-2" style="margin-top: 16px">
      <div class="card-section">
        <div class="section-title">
          <svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="10"/><line x1="12" y1="16" x2="12" y2="12"/><line x1="12" y1="8" x2="12.01" y2="8"/></svg>
          温馨提示
        </div>
        <ul class="notice-list">
          <li>
            <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="#0891b2" stroke-width="2"><circle cx="12" cy="12" r="10"/><polyline points="12 6 12 12 16 14"/></svg>
            请按预约时段提前 15 分钟到达医院
          </li>
          <li>
            <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="#0891b2" stroke-width="2"><circle cx="12" cy="12" r="10"/><polyline points="12 6 12 12 16 14"/></svg>
            同一就诊人同一科室同一天只能预约一次
          </li>
          <li>
            <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="#0891b2" stroke-width="2"><circle cx="12" cy="12" r="10"/><polyline points="12 6 12 12 16 14"/></svg>
            预约后 30 分钟内可免费取消，超时将无法取消
          </li>
        </ul>
      </div>
    </div>

    <!-- Submit -->
    <div class="submit-bar fade-in fade-in-delay-3">
      <button class="submit-btn" :disabled="submitting || !patientId" @click="submit">
        <svg v-if="!submitting" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.5"><polyline points="20 6 9 17 4 12"/></svg>
        <span v-if="!submitting">确认预约</span>
        <span v-else>提交中...</span>
      </button>
    </div>
  </div>
</template>

<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { appointmentApi, patientApi, scheduleApi } from '@/api'
import type { Patient, ScheduleVO } from '@/types'

const route = useRoute()
const router = useRouter()
const schedule = ref<ScheduleVO>()
const patients = ref<Patient[]>([])
const patientId = ref<number>()
const submitting = ref(false)
const doctorId = ref<number>()

const load = async () => {
  patients.value = (await patientApi.list()) as any
  if (patients.value.length) patientId.value = patients.value[0].id

  const sid = Number(route.params.scheduleId)
  doctorId.value = Number(route.query.doctorId)

  try {
    const res = await fetch(`/appointment/api/schedules/${sid}`)
    if (res.ok) {
      const body = await res.json()
      if (body.code === 0) schedule.value = body.data
    }
  } catch {
    // Fallback
    if (doctorId.value) {
      try {
        const all: any = await scheduleApi.byDoctor(doctorId.value)
        schedule.value = all.find((s: any) => s.id === sid)
      } catch {}
    }
  }
}

const submit = async () => {
  if (!patientId.value) return ElMessage.warning('请选择就诊人')
  submitting.value = true
  try {
    const data: any = await appointmentApi.book(Number(route.params.scheduleId), patientId.value)
    ElMessage.success('预约成功')
    router.push(`/booking-success/${data.id}`)
  } catch (e: any) {
    ElMessage.error(e?.message || '预约失败，请稍后重试')
  } finally {
    submitting.value = false
  }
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

.booking-card {
  overflow: hidden;
}

.card-section {
  padding: 24px;
}

.info-grid {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 16px;
}

.info-item {
  display: flex;
  flex-direction: column;
  gap: 4px;
}

.info-label {
  font-size: 12px;
  color: var(--text-muted);
  font-weight: 500;
  text-transform: uppercase;
  letter-spacing: 0.5px;
}

.info-value {
  font-size: 15px;
  color: var(--text-primary);
  font-weight: 500;
}

/* Patient Selection */
.patient-options {
  display: flex;
  flex-direction: column;
  gap: 10px;
}

.patient-option {
  display: flex;
  align-items: center;
  gap: 14px;
  padding: 16px;
  border: 1.5px solid var(--border);
  border-radius: 12px;
  cursor: pointer;
  transition: all 0.2s ease;
}

.patient-option:hover {
  border-color: var(--primary-light);
  background: var(--primary-bg);
}

.patient-option.selected {
  border-color: var(--primary);
  background: var(--primary-bg);
}

.option-radio {
  width: 20px;
  height: 20px;
  border-radius: 50%;
  border: 2px solid var(--border);
  display: flex;
  align-items: center;
  justify-content: center;
  flex-shrink: 0;
  transition: all 0.2s;
}

.patient-option.selected .option-radio {
  border-color: var(--primary);
}

.radio-dot {
  width: 10px;
  height: 10px;
  border-radius: 50%;
  background: var(--primary);
}

.option-info {
  flex: 1;
}

.option-name {
  font-size: 15px;
  font-weight: 600;
  color: var(--text-primary);
  display: flex;
  align-items: center;
}

.option-detail {
  font-size: 12px;
  color: var(--text-muted);
  margin-top: 2px;
}

.option-phone {
  font-size: 13px;
  color: var(--text-secondary);
}

/* Empty */
.empty-patients {
  text-align: center;
  padding: 32px 0;
}

.empty-patients-icon {
  font-size: 40px;
  margin-bottom: 8px;
}

.empty-patients p {
  color: var(--text-muted);
  font-size: 14px;
  margin: 0 0 16px;
}

/* Notice */
.notice-list {
  list-style: none;
  padding: 0;
  margin: 0;
}

.notice-list li {
  display: flex;
  align-items: center;
  gap: 8px;
  padding: 8px 0;
  font-size: 14px;
  color: var(--text-secondary);
}

.notice-list li svg {
  flex-shrink: 0;
}

/* Submit */
.submit-bar {
  margin-top: 24px;
  text-align: center;
}

.submit-btn {
  display: inline-flex;
  align-items: center;
  gap: 8px;
  padding: 14px 48px;
  border: none;
  border-radius: 12px;
  background: var(--primary-gradient);
  color: white;
  font-size: 16px;
  font-weight: 600;
  cursor: pointer;
  transition: all 0.25s ease;
  box-shadow: 0 4px 14px rgba(8,145,178,0.3);
}

.submit-btn:hover:not(:disabled) {
  transform: translateY(-2px);
  box-shadow: 0 6px 20px rgba(8,145,178,0.4);
}

.submit-btn:disabled {
  opacity: 0.5;
  cursor: not-allowed;
}

.doctor-btn {
  padding: 9px 20px;
  border: 1px solid var(--primary);
  background: transparent;
  color: var(--primary);
  border-radius: 8px;
  font-size: 14px;
  cursor: pointer;
  transition: all 0.2s;
}

.doctor-btn:hover {
  background: var(--primary);
  color: white;
}
</style>
