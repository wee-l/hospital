<template>
  <div class="page page-wide">
    <div class="page-header">
      <h1 class="page-title">选择科室</h1>
      <div class="search-box">
        <svg class="search-icon" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="#94a3b8" stroke-width="2.5" stroke-linecap="round" stroke-linejoin="round"><circle cx="11" cy="11" r="8"/><line x1="21" y1="21" x2="16.65" y2="16.65"/></svg>
        <input v-model="keyword" type="text" placeholder="搜索科室名称..." @input="onSearch" />
        <button v-if="keyword" class="clear-btn" @click="keyword=''; onSearch()">✕</button>
      </div>
    </div>

    <div class="dept-grid">
      <div
        v-for="(d, idx) in list"
        :key="d.id"
        class="dept-card glass-card fade-in"
        :class="`fade-in-delay-${(idx % 4) + 1}`"
        @click="$router.push(`/departments/${d.id}/doctors`)"
      >
        <div class="dept-icon">{{ categoryIcon(d.name) }}</div>
        <div class="dept-info">
          <h3 class="dept-name">{{ d.name }}</h3>
          <p class="dept-desc">{{ d.description }}</p>
        </div>
        <div class="dept-arrow">
          <svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="#94a3b8" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><polyline points="9 18 15 12 9 6"/></svg>
        </div>
      </div>
    </div>

    <div v-if="!loading && !list.length" class="empty-state">
      <div class="empty-icon">🔍</div>
      <p class="empty-text">未找到匹配的科室</p>
    </div>
  </div>
</template>

<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { departmentApi } from '@/api'
import type { Department } from '@/types'

const list = ref<Department[]>([])
const keyword = ref('')
const loading = ref(false)

const load = async () => {
  loading.value = true
  try {
    list.value = (await departmentApi.list(keyword.value)) as any
  } finally {
    loading.value = false
  }
}
const onSearch = () => load()

const categoryIcon = (name: string) => {
  const map: Record<string, string> = {
    '内': '🫁', '外': '🩺', '妇': '🤰', '儿': '👶',
    '眼': '👁️', '耳': '👂', '鼻': '👃', '口': '🦷',
    '皮': '🧴', '神': '🧠', '骨': '🦴', '心': '❤️',
    '中': '🌿', '急': '🚑', '康': '💪', '营': '🥗'
  }
  for (const [k, v] of Object.entries(map)) {
    if (name.includes(k)) return v
  }
  return '🏥'
}

onMounted(load)
</script>

<style scoped>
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
  transition: all 0.15s ease;
}

.clear-btn:hover {
  background: var(--border);
  color: var(--text-secondary);
}

.dept-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
  gap: 14px;
}

.dept-card {
  display: flex;
  align-items: center;
  gap: 16px;
  padding: 20px;
  cursor: pointer;
  transition: all 0.25s ease;
}

.dept-card:hover {
  transform: translateY(-2px);
  box-shadow: var(--shadow-md);
}

.dept-icon {
  width: 48px;
  height: 48px;
  border-radius: 12px;
  background: var(--primary-bg);
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 22px;
  flex-shrink: 0;
}

.dept-info {
  flex: 1;
  min-width: 0;
}

.dept-name {
  font-size: 16px;
  font-weight: 600;
  color: var(--text-primary);
  margin: 0 0 4px;
}

.dept-desc {
  font-size: 13px;
  color: var(--text-secondary);
  margin: 0;
  line-height: 1.5;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.dept-arrow {
  flex-shrink: 0;
  opacity: 0;
  transform: translateX(-4px);
  transition: all 0.2s ease;
}

.dept-card:hover .dept-arrow {
  opacity: 1;
  transform: translateX(0);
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
