<template>
  <div class="page">
    <el-page-header @back="$router.back()" content="确认预约信息" style="margin-bottom: 16px" />

    <el-card v-if="schedule">
      <h3>就诊信息</h3>
      <el-descriptions :column="2" border>
        <el-descriptions-item label="医生">{{ schedule.doctorName }}</el-descriptions-item>
        <el-descriptions-item label="职称">{{ schedule.doctorTitle }}</el-descriptions-item>
        <el-descriptions-item label="日期">{{ schedule.scheduleDate }}</el-descriptions-item>
        <el-descriptions-item label="时段">{{ schedule.timeSlot === 'AM' ? '上午' : '下午' }}</el-descriptions-item>
        <el-descriptions-item label="剩余号源">{{ schedule.remaining }}</el-descriptions-item>
      </el-descriptions>
    </el-card>

    <el-card style="margin-top: 16px">
      <h3>选择就诊人</h3>
      <el-radio-group v-model="patientId">
        <el-radio v-for="p in patients" :key="p.id" :label="p.id" border style="margin-bottom: 8px">
          {{ p.name }} - {{ p.idCard }}
        </el-radio>
      </el-radio-group>
      <div v-if="!patients.length">
        <el-empty description="尚未添加就诊人">
          <el-button type="primary" @click="$router.push('/patients')">去添加</el-button>
        </el-empty>
      </div>
    </el-card>

    <el-card style="margin-top: 16px">
      <h3>注意事项</h3>
      <ul style="color:#606266; font-size: 14px">
        <li>请按预约时段提前 15 分钟到达医院。</li>
        <li>同一就诊人同一科室同一天只能预约一次。</li>
        <li>预约成功后 30 分钟内可免费取消，超过后将无法取消。</li>
      </ul>
    </el-card>

    <div style="margin-top: 16px; text-align: center">
      <el-button type="primary" size="large" :loading="submitting" @click="submit">
        提交预约
      </el-button>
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

const load = async () => {
  patients.value = (await patientApi.list()) as any
  if (patients.value.length) patientId.value = patients.value[0].id
  
  const sid = Number(route.params.scheduleId)
  try {
    // Try direct fetch via /schedules/{id}
    const res = await fetch(`/appointment/api/schedules/${sid}`)
    if (res.ok) {
      const body = await res.json()
      if (body.code === 0) schedule.value = body.data
    }
  } catch {}
  
  // Fallback: try via doctorId
  if (!schedule.value) {
    const doctorId = route.query.doctorId
    if (doctorId) {
      try {
        const all: any = await scheduleApi.byDoctor(Number(doctorId))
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
  } finally {
    submitting.value = false
  }
}

onMounted(load)
</script>
