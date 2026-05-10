<template>
  <div class="page page-wide">
    <div class="breadcrumb">
      <router-link to="/departments">科室列表</router-link>
      <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="#94a3b8" stroke-width="2"><polyline points="9 18 15 12 9 6"/></svg>
      <span>医生列表</span>
    </div>

    <div class="page-header">
      <h1 class="page-title">{{ deptName || '医生列表' }}</h1>
      <div class="search-box">
        <svg class="search-icon" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="#94a3b8" stroke-width="2.5"><circle cx="11" cy="11" r="8"/><line x1="21" y1="21" x2="16.65" y2="16.65"/></svg>
        <input v-model="keyword" type="text" placeholder="搜索医生姓名、专长..." @input="onSearch" />
        <button v-if="keyword" class="clear-btn" @click="keyword=''; onSearch()">✕</button>
      </div>
    </div>

    <div class="doctor-list">
      <div v-for="(d, idx) in list" :key="d.id" class="doctor-card glass-card fade-in" :class="`fade-in-delay-${(idx % 4) + 1}`">
        <div class="doctor-main">
          <div class="doctor-avatar">{{ d.name?.charAt(0) || '医' }}</div>
          <div class="doctor-info">
            <div class="doctor-head">
              <h3 class="doctor-name">{{ d.name }}</h3>
              <span class="chip chip-primary">{{ d.title }}</span>
            </div>
            <div class="doctor-specialty">
              <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="#0891b2" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><circle cx="12" cy="12" r="10"/><line x1="12" y1="8" x2="12" y2="16"/><line x1="8" y1="12" x2="16" y2="12"/></svg>
              <span>专长：{{ d.specialty }}</span>
            </div>
            <p v-if="d.intro" class="doctor-intro">{{ d.intro }}</p>
          </div>
        </div>
        <button class="doctor-btn" @click="goSchedule(d.id)">
          查看排班
          <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.5"><polyline points="9 18 15 12 9 6"/></svg>
        </button>
      </div>
    </div>

    <div v-if="!loading && !list.length" class="empty-state">
      <div class="empty-icon">👨‍⚕️</div>
      <p class="empty-text">暂无医生信息</p>
    </div>
  </div>
</template>

<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { departmentApi, doctorApi } from '@/api'
import type { Doctor } from '@/types'

const route = useRoute()
const router = useRouter()
const list = ref<Doctor[]>([])
const keyword = ref('')
const deptName = ref('')
const loading = ref(false)

const load = async () => {
  loading.value = true
  try {
    if (keyword.value) {
      list.value = (await doctorApi.search(keyword.value)) as any
    } else {
      const id = Number(route.params.id)
      const depts: any = await departmentApi.list()
      const found = depts.find((d: any) => d.id === id)
      deptName.value = found?.name || ''
      list.value = (await doctorApi.listByDept(id)) as any
    }
  } finally {
    loading.value = false
  }
}

const onSearch = () => load()

const goSchedule = (id: number) => router.push(`/doctors/${id}/schedule`)

onMounted(load)
</script>

<style scoped>
.breadcrumb {
  display: flex;
  align-items: center;
  gap: 8px;
  margin-bottom: 16px;
  font-size: 13px;
}

.breadcrumb a {
  color: var(--text-muted);
  text-decoration: none;
  transition: color 0.15s;
}

.breadcrumb a:hover {
  color: var(--primary);
}

.breadcrumb span {
  color: var(--text-secondary);
}

.page-header {
  flex-wrap: wrap;
  gap: 12px;
}

.search-box {
  display: flex;
  align-items: center;
  gap: 8px;
  padding: 0 14px;
  background: var(--bg-card);
  border: 1px solid var(--border);
  border-radius: 10px;
  min-width: 280px;
  height: 42px;
  transition: all 0.2s ease;
}

.search-box:focus-within {
  border-color: var(--primary);
  box-shadow: 0 0 0 3px rgba(8,145,178,0.1);
}

.search-icon {
  flex-shrink: 0;
}

.search-box input {
  flex: 1;
  border: none;
  background: transparent;
  font-size: 14px;
  color: var(--text-primary);
  outline: none;
}

.search-box input::placeholder {
  color: var(--text-muted);
}

.clear-btn {
  border: none;
  background: var(--bg-alt);
  color: var(--text-muted);
  width: 22px;
  height: 22px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 11px;
  cursor: pointer;
}

.clear-btn:hover {
  background: var(--border);
  color: var(--text-secondary);
}

.doctor-list {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.doctor-card {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 20px 24px;
  gap: 16px;
}

.doctor-main {
  display: flex;
  align-items: center;
  gap: 16px;
  flex: 1;
  min-width: 0;
}

.doctor-avatar {
  width: 52px;
  height: 52px;
  border-radius: 14px;
  background: var(--primary-gradient);
  color: white;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 20px;
  font-weight: 700;
  flex-shrink: 0;
}

.doctor-info {
  flex: 1;
  min-width: 0;
}

.doctor-head {
  display: flex;
  align-items: center;
  gap: 8px;
  margin-bottom: 6px;
}

.doctor-name {
  font-size: 16px;
  font-weight: 600;
  color: var(--text-primary);
  margin: 0;
}

.doctor-specialty {
  display: flex;
  align-items: center;
  gap: 6px;
  font-size: 13px;
  color: var(--text-secondary);
  margin-bottom: 4px;
}

.doctor-intro {
  font-size: 13px;
  color: var(--text-muted);
  margin: 0;
  line-height: 1.5;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.doctor-btn {
  display: inline-flex;
  align-items: center;
  gap: 6px;
  padding: 9px 18px;
  border: 1px solid var(--primary);
  background: transparent;
  color: var(--primary);
  border-radius: 8px;
  font-size: 13px;
  font-weight: 500;
  cursor: pointer;
  white-space: nowrap;
  transition: all 0.2s ease;
  flex-shrink: 0;
}

.doctor-btn:hover {
  background: var(--primary);
  color: white;
}

.empty-state {
  text-align: center;
  padding: 60px 20px;
}

.empty-icon {
  font-size: 48px;
  margin-bottom: 12px;
}

.empty-text {
  color: var(--text-muted);
  font-size: 15px;
}
</style>
