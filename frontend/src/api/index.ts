import http from '@/utils/http'

export const authApi = {
  login: (data: { account: string; password: string }) =>
    http.post('/auth/login', data),
  register: (data: { phone?: string; email?: string; password: string; nickname?: string }) =>
    http.post('/auth/register', data)
}

export const patientApi = {
  list: () => http.get('/patients'),
  create: (data: any) => http.post('/patients', data),
  update: (id: number, data: any) => http.put(`/patients/${id}`, data),
  remove: (id: number) => http.delete(`/patients/${id}`)
}

export const departmentApi = {
  list: (keyword?: string) => http.get('/departments', { params: { keyword } })
}

export const doctorApi = {
  listByDept: (departmentId: number) => http.get('/doctors', { params: { departmentId } }),
  search: (keyword: string) => http.get('/doctors', { params: { keyword } }),
  detail: (id: number) => http.get(`/doctors/${id}`)
}

export const scheduleApi = {
  byDoctor: (doctorId: number) => http.get('/schedules', { params: { doctorId, days: 7 } })
}

export const appointmentApi = {
  book: (scheduleId: number, patientId: number) =>
    http.post('/appointments', { scheduleId, patientId }),
  mine: () => http.get('/appointments'),
  detail: (id: number) => http.get(`/appointments/${id}`),
  cancel: (id: number) => http.post(`/appointments/${id}/cancel`)
}

export const adminApi = {
  upsertSchedule: (data: any) => http.post('/admin/schedules', data),
  daily: (date: string) => http.get('/admin/stats/daily', { params: { date } }),
  deptStats: () => http.get('/admin/stats/department')
}
