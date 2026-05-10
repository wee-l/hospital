<template>
  <div class="page">
    <el-result icon="success" title="预约成功" sub-title="请记录您的预约号，按时就诊">
      <template #extra>
        <div v-if="data" class="card" style="text-align: left; max-width: 500px; margin: 0 auto">
          <h3 style="margin-top: 0">预约号：{{ data.appointmentNo }}</h3>
          <el-descriptions :column="1" border>
            <el-descriptions-item label="就诊人">{{ data.patientName }}</el-descriptions-item>
            <el-descriptions-item label="科室">{{ data.departmentName }}</el-descriptions-item>
            <el-descriptions-item label="医生">{{ data.doctorName }} ({{ data.doctorTitle }})</el-descriptions-item>
            <el-descriptions-item label="日期">{{ data.scheduleDate }}</el-descriptions-item>
            <el-descriptions-item label="时段">{{ data.timeSlot === 'AM' ? '上午' : '下午' }}</el-descriptions-item>
            <el-descriptions-item label="通知状态">{{ data.notifyStatus === 'SENT' ? '已发送' : '未发送' }}</el-descriptions-item>
          </el-descriptions>
          <p style="color:#909399; font-size: 13px; margin-top: 12px">
            注意事项：请提前 15 分钟到达医院；预约后 30 分钟内可免费取消。
          </p>
        </div>
        <div style="margin-top: 16px">
          <el-button @click="$router.push('/appointments')">查看我的预约</el-button>
          <el-button type="primary" @click="$router.push('/departments')">继续挂号</el-button>
        </div>
      </template>
    </el-result>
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
  data.value = (await appointmentApi.detail(Number(route.params.id))) as any
})
</script>
