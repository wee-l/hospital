import http from '@/utils/http';
export const authApi = {
    login: (data) => http.post('/auth/login', data),
    register: (data) => http.post('/auth/register', data)
};
export const patientApi = {
    list: () => http.get('/patients'),
    create: (data) => http.post('/patients', data),
    update: (id, data) => http.put(`/patients/${id}`, data),
    remove: (id) => http.delete(`/patients/${id}`)
};
export const departmentApi = {
    list: (keyword) => http.get('/departments', { params: { keyword } })
};
export const doctorApi = {
    listByDept: (departmentId) => http.get('/doctors', { params: { departmentId } }),
    search: (keyword) => http.get('/doctors', { params: { keyword } }),
    detail: (id) => http.get(`/doctors/${id}`)
};
export const scheduleApi = {
    byDoctor: (doctorId) => http.get('/schedules', { params: { doctorId, days: 7 } })
};
export const appointmentApi = {
    book: (scheduleId, patientId) => http.post('/appointments', { scheduleId, patientId }),
    mine: () => http.get('/appointments'),
    detail: (id) => http.get(`/appointments/${id}`),
    cancel: (id) => http.post(`/appointments/${id}/cancel`)
};
export const adminApi = {
    upsertSchedule: (data) => http.post('/admin/schedules', data),
    daily: (date) => http.get('/admin/stats/daily', { params: { date } }),
    deptStats: () => http.get('/admin/stats/department')
};
