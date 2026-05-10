<template>
  <div class="page">
    <el-page-header @back="$router.back()" content="医生排班 - 选择号源" style="margin-bottom: 16px" />
    <el-card v-if="doctor">
      <h2 style="margin: 0">{{ doctor.name }} <el-tag>{{ doctor.title }}</el-tag></h2>
      <p style="color:#606266">{{ doctor.specialty }}</p>
    </el-card>

    <h3 style="margin-top: 24px">未来 7 天排班</h3>
    <div class="schedule-grid">
      <div class="schedule-cell header">时段</div>
      <div v-for="d in dates" :key="d" class="schedule-cell header">{{ formatDate(d) }}</div>

      <div class="schedule-cell header">上午</div>
      <div v-for="d in dates" :key="'am-' + d"
           class="schedule-cell"
           :class="cellClass(getCell(d, 'AM'))"
           @click="onSelect(getCell(d, 'AM'))">
        {{ cellText(getCell(d, 'AM')) }}
      </div>

      <div class="schedule-cell header">下午</div>
      <div v-for="d in dates" :key="'pm-' + d"
           class="schedule-cell"
           :class="cellClass(getCell(d, 'PM'))"
           @click="onSelect(getCell(d, 'PM'))">
        {{ cellText(getCell(d, 'PM')) }}
      </div>
    </div>

    <div style="margin-top: 16px; color:#909399; font-size: 13px">
      点击可预约的号源即可进入预约页面。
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

const dates = computed(() => Array.from(new Set(list.value.map(s => s.scheduleDate))))

const getCell = (date: string, slot: 'AM' | 'PM') =>
  list.value.find(s => s.scheduleDate === date && s.timeSlot === slot)

const cellClass = (s?: ScheduleVO) => {
  if (!s) return 'stopped'
  if (s.status === 'STOPPED') return 'stopped'
  if (s.status === 'FULL' || s.remaining === 0) return 'full'
  return 'available'
}

const cellText = (s?: ScheduleVO) => {
  if (!s) return '-'
  if (s.status === 'STOPPED') return '停诊'
  if (s.remaining === 0 || s.status === 'FULL') return '已约满'
  return `余 ${s.remaining}`
}

const formatDate = (d: string) => {
  const date = new Date(d)
  const week = ['日', '一', '二', '三', '四', '五', '六'][date.getDay()]
  return `${date.getMonth() + 1}/${date.getDate()}\n周${week}`
}

const onSelect = (s?: ScheduleVO) => {
  if (!s) return
  if (s.status === 'STOPPED') return ElMessage.info('该时段停诊')
  if (s.remaining === 0 || s.status === 'FULL') return ElMessage.info('该时段已约满')
  router.push({ path: `/booking/${s.id}`, query: { doctorId: s.doctorId } })
}

const load = async () => {
  const id = Number(route.params.id)
  doctor.value = (await doctorApi.detail(id)) as any
  list.value = (await scheduleApi.byDoctor(id)) as any
}
onMounted(load)
</script>

<style scoped>
.schedule-cell { white-space: pre-line }
</style>
