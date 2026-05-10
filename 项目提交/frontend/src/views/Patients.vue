<template>
  <div class="page">
    <div style="display: flex; justify-content: space-between; align-items: center">
      <h2>就诊人管理</h2>
      <el-button type="primary" @click="openDialog()">添加就诊人</el-button>
    </div>
    <el-table :data="list" stripe>
      <el-table-column prop="name" label="姓名" />
      <el-table-column prop="idCard" label="身份证号" />
      <el-table-column prop="phone" label="手机号" />
      <el-table-column prop="gender" label="性别" />
      <el-table-column label="操作" width="200">
        <template #default="{ row }">
          <el-button size="small" @click="openDialog(row)">编辑</el-button>
          <el-button size="small" type="danger" @click="remove(row.id)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-dialog v-model="visible" :title="editing.id ? '编辑就诊人' : '添加就诊人'" width="480px">
      <el-form :model="editing" label-width="80px">
        <el-form-item label="姓名"><el-input v-model="editing.name" /></el-form-item>
        <el-form-item label="身份证号"><el-input v-model="editing.idCard" /></el-form-item>
        <el-form-item label="手机号"><el-input v-model="editing.phone" /></el-form-item>
        <el-form-item label="性别">
          <el-radio-group v-model="editing.gender">
            <el-radio label="男">男</el-radio>
            <el-radio label="女">女</el-radio>
          </el-radio-group>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="visible = false">取消</el-button>
        <el-button type="primary" @click="save">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { onMounted, reactive, ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { patientApi } from '@/api'
import type { Patient } from '@/types'

const list = ref<Patient[]>([])
const visible = ref(false)
const editing = reactive<Patient & { id?: number }>({ name: '', idCard: '', phone: '', gender: '男' })

const load = async () => { list.value = (await patientApi.list()) as any }

const openDialog = (row?: Patient) => {
  if (row) Object.assign(editing, row)
  else Object.assign(editing, { id: undefined, name: '', idCard: '', phone: '', gender: '男' })
  visible.value = true
}

const save = async () => {
  if (!editing.name || !editing.idCard || !editing.phone) {
    ElMessage.warning('请填写完整信息')
    return
  }
  if (editing.id) await patientApi.update(editing.id, editing)
  else await patientApi.create(editing)
  ElMessage.success('保存成功')
  visible.value = false
  load()
}

const remove = (id: number) => {
  ElMessageBox.confirm('确定删除此就诊人？', '提示', { type: 'warning' })
    .then(async () => {
      await patientApi.remove(id)
      ElMessage.success('已删除')
      load()
    })
    .catch(() => {})
}

onMounted(load)
</script>
