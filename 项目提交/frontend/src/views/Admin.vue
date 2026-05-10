<template>
  <div class="page">
    <h2>管理后台</h2>
    <el-tabs v-model="tab">
      <el-tab-pane label="数据统计" name="stats">
        <el-card>
          <h3>每日预约量</h3>
          <el-date-picker v-model="date" type="date" value-format="YYYY-MM-DD" @change="loadDaily" />
          <p style="margin-top: 12px; font-size: 18px">
            {{ date }} 共预约 <strong style="color:#409eff">{{ daily?.count ?? 0 }}</strong> 单
          </p>
        </el-card>
        <el-card style="margin-top: 16px">
          <h3>科室预约量排行</h3>
          <el-table :data="deptStats">
            <el-table-column type="index" label="排名" width="80" />
            <el-table-column prop="departmentName" label="科室" />
            <el-table-column prop="count" label="预约总数" />
          </el-table>
        </el-card>
      </el-tab-pane>

      <el-tab-pane label="排班管理" name="schedule">
        <el-card>
          <h3>设置医生号源</h3>
          <el-form :model="form" label-width="100px" inline>
            <el-form-item label="医生">
              <el-select v-model="form.doctorId" placeholder="选择医生" style="width: 180px">
                <el-option v-for="d in doctors" :key="d.id" :label="d.name" :value="d.id" />
              </el-select>
            </el-form-item>
            <el-form-item label="日期">
              <el-date-picker v-model="form.scheduleDate" type="date" value-format="YYYY-MM-DD" />
            </el-form-item>
            <el-form-item label="时段">
              <el-select v-model="form.timeSlot" style="width: 100px">
                <el-option label="上午" value="AM" />
                <el-option label="下午" value="PM" />
              </el-select>
            </el-form-item>
            <el-form-item label="号源数">
              <el-input-number v-model="form.totalCount" :min="0" :max="100" />
            </el-form-item>
            <el-form-item label="状态">
              <el-select v-model="form.status" style="width: 120px">
                <el-option label="可预约" value="AVAILABLE" />
                <el-option label="停诊" value="STOPPED" />
              </el-select>
            </el-form-item>
            <el-form-item>
              <el-button type="primary" @click="saveSchedule">保存</el-button>
            </el-form-item>
          </el-form>
        </el-card>

        <el-card style="margin-top: 16px" v-if="form.doctorId">
          <h3>该医生未来 7 天号源</h3>
          <el-table :data="docSchedules">
            <el-table-column prop="scheduleDate" label="日期" />
            <el-table-column label="时段">
              <template #default="{ row }">{{ row.timeSlot === 'AM' ? '上午' : '下午' }}</template>
            </el-table-column>
            <el-table-column prop="totalCount" label="总号源" />
            <el-table-column prop="bookedCount" label="已预约" />
            <el-table-column prop="remaining" label="剩余" />
            <el-table-column prop="status" label="状态" />
          </el-table>
        </el-card>
      </el-tab-pane>
    </el-tabs>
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

const doctors = ref<any[]>([])
const docSchedules = ref<any[]>([])
const form = reactive({
  doctorId: undefined as number | undefined,
  scheduleDate: new Date().toISOString().substring(0, 10),
  timeSlot: 'AM',
  totalCount: 12,
  status: 'AVAILABLE'
})

const loadDaily = async () => { daily.value = await adminApi.daily(date.value) }
const loadDept = async () => { deptStats.value = (await adminApi.deptStats()) as any }

const loadDoctors = async () => {
  const depts: any = await departmentApi.list()
  const all: any[] = []
  for (const d of depts) {
    const list: any = await doctorApi.listByDept(d.id)
    list.forEach((doc: any) => all.push({ ...doc, deptName: d.name }))
  }
  doctors.value = all.map(d => ({ ...d, name: `${d.deptName} - ${d.name}` }))
}

const loadDocSchedules = async () => {
  if (!form.doctorId) return
  docSchedules.value = (await scheduleApi.byDoctor(form.doctorId)) as any
}

watch(() => form.doctorId, loadDocSchedules)

const saveSchedule = async () => {
  if (!form.doctorId) return ElMessage.warning('请选择医生')
  await adminApi.upsertSchedule(form)
  ElMessage.success('保存成功')
  loadDocSchedules()
}

onMounted(() => {
  loadDaily()
  loadDept()
  loadDoctors()
})
</script>
