<template>
  <div class="page page-wide">
    <div class="page-header">
      <h1 class="page-title">就诊人管理</h1>
      <button class="add-btn" @click="openDialog()">
        <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.5"><line x1="12" y1="5" x2="12" y2="19"/><line x1="5" y1="12" x2="19" y2="12"/></svg>
        添加就诊人
      </button>
    </div>

    <div v-if="list.length" class="patient-grid">
      <div
        v-for="(p, idx) in list"
        :key="p.id"
        class="patient-card glass-card fade-in"
        :class="`fade-in-delay-${(idx % 4) + 1}`"
      >
        <div class="patient-card-top">
          <div class="patient-avatar">{{ p.name?.charAt(0) || '?' }}</div>
          <div class="patient-meta">
            <div class="patient-name">{{ p.name }}
              <span class="chip chip-muted" style="margin-left: 6px;">{{ p.gender }}</span>
            </div>
            <div class="patient-id">{{ p.idCard }}</div>
            <div class="patient-phone">
              <svg width="12" height="12" viewBox="0 0 24 24" fill="none" stroke="#94a3b8" stroke-width="2"><rect x="5" y="2" width="14" height="20" rx="2"/><line x1="12" y1="18" x2="12.01" y2="18"/></svg>
              {{ p.phone }}
            </div>
          </div>
        </div>
        <div class="patient-card-actions">
          <button class="action-btn edit-btn" @click="openDialog(p)">
            <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M11 4H4a2 2 0 0 0-2 2v14a2 2 0 0 0 2 2h14a2 2 0 0 0 2-2v-7"/><path d="M18.5 2.5a2.121 2.121 0 0 1 3 3L12 15l-4 1 1-4 9.5-9.5z"/></svg>
            编辑
          </button>
          <button class="action-btn del-btn" @click="remove(p.id)">
            <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><polyline points="3 6 5 6 21 6"/><path d="M19 6v14a2 2 0 0 1-2 2H7a2 2 0 0 1-2-2V6m3 0V4a2 2 0 0 1 2-2h4a2 2 0 0 1 2 2v2"/></svg>
            删除
          </button>
        </div>
      </div>
    </div>

    <div v-else class="empty-state">
      <div class="empty-icon">👤</div>
      <p class="empty-text">暂无就诊人信息</p>
      <button class="add-btn" @click="openDialog()">添加就诊人</button>
    </div>

    <!-- Dialog -->
    <div v-if="visible" class="dialog-overlay" @click.self="visible = false">
      <div class="dialog-card glass-card fade-in">
        <div class="dialog-header">
          <h3>{{ editing.id ? '编辑就诊人' : '添加就诊人' }}</h3>
          <button class="dialog-close" @click="visible = false">✕</button>
        </div>
        <div class="dialog-body">
          <div class="form-group">
            <label>姓名</label>
            <input v-model="editing.name" type="text" placeholder="请输入就诊人姓名" />
          </div>
          <div class="form-group">
            <label>身份证号</label>
            <input v-model="editing.idCard" type="text" placeholder="请输入身份证号码" />
          </div>
          <div class="form-group">
            <label>手机号</label>
            <input v-model="editing.phone" type="text" placeholder="请输入手机号码" />
          </div>
          <div class="form-group">
            <label>性别</label>
            <div class="gender-options">
              <label class="gender-option" :class="{ active: editing.gender === '男' }">
                <input type="radio" v-model="editing.gender" value="男" />
                <span>男</span>
              </label>
              <label class="gender-option" :class="{ active: editing.gender === '女' }">
                <input type="radio" v-model="editing.gender" value="女" />
                <span>女</span>
              </label>
            </div>
          </div>
        </div>
        <div class="dialog-footer">
          <button class="btn-cancel" @click="visible = false">取消</button>
          <button class="btn-save" @click="save">确定</button>
        </div>
      </div>
    </div>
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
  if (row) {
    const clone = { name: row.name, idCard: row.idCard, phone: row.phone, gender: row.gender || '男', id: row.id }
    Object.assign(editing, clone)
  } else Object.assign(editing, { id: undefined, name: '', idCard: '', phone: '', gender: '男' })
  visible.value = true
}

const save = async () => {
  if (!editing.name || !editing.idCard || !editing.phone) {
    ElMessage.warning('请填写完整信息')
    return
  }
  try {
    if (editing.id) await patientApi.update(editing.id, editing as Patient)
    else {
      const { id, ...createData } = editing
      await patientApi.create(createData)
    }
    ElMessage.success('保存成功')
    visible.value = false
    load()
  } catch (e: any) {
    ElMessage.error(e?.message || '保存失败')
  }
}

const remove = (id: number | undefined) => {
  if (!id) return
  ElMessageBox.confirm('确定删除此就诊人？', '提示', {
    confirmButtonText: '确定删除',
    cancelButtonText: '取消',
    type: 'warning',
  }).then(async () => {
    try {
      await patientApi.remove(id)
      ElMessage.success('已删除')
      load()
    } catch (e: any) {
      ElMessage.error(e?.message || '删除失败')
    }
  }).catch(() => {})
}

onMounted(load)
</script>

<style scoped>
.add-btn {
  display: inline-flex;
  align-items: center;
  gap: 6px;
  padding: 10px 20px;
  border: none;
  border-radius: 10px;
  background: var(--primary-gradient);
  color: white;
  font-size: 14px;
  font-weight: 500;
  cursor: pointer;
  transition: all 0.25s ease;
}

.add-btn:hover {
  box-shadow: 0 4px 14px rgba(8,145,178,0.35);
  transform: translateY(-1px);
}

.patient-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
  gap: 14px;
}

.patient-card {
  padding: 20px;
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.patient-card-top {
  display: flex;
  gap: 14px;
  align-items: center;
}

.patient-avatar {
  width: 48px;
  height: 48px;
  border-radius: 12px;
  background: linear-gradient(135deg, #22d3ee, #0891b2);
  color: white;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 18px;
  font-weight: 700;
  flex-shrink: 0;
}

.patient-meta {
  flex: 1;
  min-width: 0;
}

.patient-name {
  font-size: 16px;
  font-weight: 600;
  color: var(--text-primary);
  display: flex;
  align-items: center;
  margin-bottom: 2px;
}

.patient-id {
  font-size: 12px;
  color: var(--text-muted);
  margin-bottom: 4px;
  font-family: 'SF Mono', 'Fira Code', monospace;
}

.patient-phone {
  font-size: 13px;
  color: var(--text-secondary);
  display: flex;
  align-items: center;
  gap: 4px;
}

.patient-card-actions {
  display: flex;
  gap: 8px;
  border-top: 1px solid var(--border-light);
  padding-top: 12px;
}

.action-btn {
  flex: 1;
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 6px;
  padding: 8px;
  border-radius: 8px;
  font-size: 13px;
  cursor: pointer;
  transition: all 0.2s;
}

.edit-btn {
  border: 1px solid var(--border);
  background: transparent;
  color: var(--text-secondary);
}

.edit-btn:hover {
  border-color: var(--primary);
  color: var(--primary);
  background: var(--primary-bg);
}

.del-btn {
  border: 1px solid var(--danger);
  background: transparent;
  color: var(--danger);
}

.del-btn:hover {
  background: var(--danger);
  color: white;
}

.empty-state {
  text-align: center;
  padding: 80px 20px;
}

.empty-icon {
  font-size: 48px;
  margin-bottom: 12px;
}

.empty-text {
  color: var(--text-muted);
  font-size: 15px;
  margin: 0 0 20px;
}

/* Dialog */
.dialog-overlay {
  position: fixed;
  inset: 0;
  background: rgba(15,23,42,0.4);
  backdrop-filter: blur(4px);
  display: flex;
  align-items: center;
  justify-content: center;
  z-index: 1000;
}

.dialog-card {
  width: 480px;
  max-width: 90vw;
  padding: 0;
  overflow: hidden;
}

.dialog-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 20px 24px;
  border-bottom: 1px solid var(--border-light);
}

.dialog-header h3 {
  font-size: 17px;
  font-weight: 600;
  color: var(--text-primary);
  margin: 0;
}

.dialog-close {
  width: 28px;
  height: 28px;
  border: none;
  background: var(--bg-alt);
  color: var(--text-muted);
  border-radius: 8px;
  font-size: 14px;
  cursor: pointer;
  display: flex;
  align-items: center;
  justify-content: center;
}

.dialog-close:hover {
  background: var(--border);
  color: var(--text-secondary);
}

.dialog-body {
  padding: 20px 24px;
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.form-group {
  display: flex;
  flex-direction: column;
  gap: 6px;
}

.form-group label {
  font-size: 13px;
  font-weight: 500;
  color: var(--text-primary);
}

.form-group input[type="text"] {
  height: 42px;
  padding: 0 14px;
  border: 1px solid var(--border);
  border-radius: 10px;
  background: var(--bg-input);
  font-size: 14px;
  color: var(--text-primary);
  outline: none;
  transition: all 0.2s;
}

.form-group input[type="text"]:focus {
  border-color: var(--primary);
  box-shadow: 0 0 0 3px rgba(8,145,178,0.1);
}

.gender-options {
  display: flex;
  gap: 10px;
}

.gender-option {
  flex: 1;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 10px;
  border: 1.5px solid var(--border);
  border-radius: 10px;
  cursor: pointer;
  transition: all 0.2s;
}

.gender-option.active {
  border-color: var(--primary);
  background: var(--primary-bg);
  color: var(--primary);
}

.gender-option input { display: none; }

.gender-option span {
  font-size: 14px;
  font-weight: 500;
}

.dialog-footer {
  display: flex;
  gap: 10px;
  padding: 16px 24px;
  border-top: 1px solid var(--border-light);
  justify-content: flex-end;
}

.btn-cancel {
  padding: 9px 20px;
  border: 1px solid var(--border);
  background: white;
  color: var(--text-secondary);
  border-radius: 8px;
  font-size: 14px;
  cursor: pointer;
}

.btn-cancel:hover {
  border-color: var(--text-muted);
}

.btn-save {
  padding: 9px 24px;
  border: none;
  background: var(--primary-gradient);
  color: white;
  border-radius: 8px;
  font-size: 14px;
  font-weight: 500;
  cursor: pointer;
  transition: all 0.2s;
}

.btn-save:hover {
  box-shadow: 0 2px 8px rgba(8,145,178,0.3);
}
</style>
