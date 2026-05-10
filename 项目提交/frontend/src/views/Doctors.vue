<template>
  <div class="page">
    <el-page-header @back="$router.back()" :title="'返回'" content="医生列表" style="margin-bottom: 16px" />
    <el-input v-model="keyword" placeholder="搜索医生姓名" style="max-width: 320px; margin-bottom: 16px"
              clearable @input="onSearch" />
    <div v-for="d in list" :key="d.id" class="doctor-card">
      <div>
        <h3 style="margin: 0">{{ d.name }} <el-tag size="small">{{ d.title }}</el-tag></h3>
        <p style="color:#606266; margin: 6px 0">专长：{{ d.specialty }}</p>
        <p style="color:#909399; margin: 0; font-size: 13px">{{ d.intro }}</p>
      </div>
      <el-button type="primary" @click="goSchedule(d.id)">查看排班</el-button>
    </div>
    <el-empty v-if="!list.length" description="暂无医生" />
  </div>
</template>

<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { doctorApi } from '@/api'
import type { Doctor } from '@/types'

const route = useRoute()
const router = useRouter()
const list = ref<Doctor[]>([])
const keyword = ref('')

const load = async () => {
  if (keyword.value) {
    list.value = (await doctorApi.search(keyword.value)) as any
  } else {
    const id = Number(route.params.id)
    list.value = (await doctorApi.listByDept(id)) as any
  }
}

const onSearch = () => load()

const goSchedule = (id: number) => router.push(`/doctors/${id}/schedule`)

onMounted(load)
</script>
