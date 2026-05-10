<template>
  <div class="page">
    <h2>科室列表</h2>
    <el-input v-model="keyword" placeholder="搜索科室名称" style="max-width: 320px; margin-bottom: 16px"
              clearable @input="onSearch" />
    <div class="dept-grid">
      <div v-for="d in list" :key="d.id" class="dept-card"
           @click="$router.push(`/departments/${d.id}/doctors`)">
        <h3>{{ d.name }}</h3>
        <p style="color:#606266; font-size: 13px">{{ d.description }}</p>
      </div>
    </div>
    <el-empty v-if="!list.length" description="暂无科室" />
  </div>
</template>

<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { departmentApi } from '@/api'
import type { Department } from '@/types'

const list = ref<Department[]>([])
const keyword = ref('')

const load = async () => {
  list.value = (await departmentApi.list(keyword.value)) as any
}
const onSearch = () => load()
onMounted(load)
</script>
