<template>
  <div class="page">
    <h2>我的预约</h2>
    <el-table :data="list" stripe>
      <el-table-column prop="appointmentNo" label="预约号" width="200" />
      <el-table-column prop="patientName" label="就诊人" width="100" />
      <el-table-column prop="departmentName" label="科室" width="100" />
      <el-table-column label="医生" width="160">
        <template #default="{ row }">{{ row.doctorName }} ({{ row.doctorTitle }})</template>
      </el-table-column>
      <el-table-column prop="scheduleDate" label="就诊日期" width="120" />
      <el-table-column label="时段" width="80">
        <template #default="{ row }">{{ row.timeSlot === 'AM' ? '上午' : '下午' }}</template>
      </el-table-column>
      <el-table-column label="状态" width="100">
        <template #default="{ row }">
          <el-tag v-if="row.status === 'PENDING'">待就诊</el-tag>
          <el-tag v-else-if="row.status === 'CANCELLED'" type="info">已取消</el-tag>
          <el-tag v-else type="success">已完成</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="120">
        <template #default="{ row }">
          <el-button v-if="row.cancellable" size="small" type="danger" @click="cancel(row.id)">
            取消
          </el-button>
          <span v-else style="color:#909399; font-size: 12px">不可取消</span>
        </template>
      </el-table-column>
    </el-table>
    <el-empty v-if="!list.length" description="暂无预约" />
  </div>
</template>

<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { appointmentApi } from '@/api'
import type { AppointmentVO } from '@/types'

const list = ref<AppointmentVO[]>([])

const load = async () => { list.value = (await appointmentApi.mine()) as any }

const cancel = (id: number) => {
  ElMessageBox.confirm('确定取消此预约吗？', '提示', { type: 'warning' })
    .then(async () => {
      await appointmentApi.cancel(id)
      ElMessage.success('已取消')
      load()
    })
    .catch(() => {})
}

onMounted(load)
</script>
