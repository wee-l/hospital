export interface User {
  userId: number
  nickname: string
  role: 'PATIENT' | 'ADMIN'
  token: string
}

export interface Patient {
  id?: number
  userId?: number
  name: string
  idCard: string
  phone: string
  gender?: string
}

export interface Department {
  id: number
  name: string
  description?: string
  icon?: string
  sortOrder?: number
}

export interface Doctor {
  id: number
  departmentId: number
  name: string
  title?: string
  specialty?: string
  intro?: string
  avatar?: string
}

export interface ScheduleVO {
  id: number
  doctorId: number
  doctorName: string
  doctorTitle: string
  scheduleDate: string
  timeSlot: 'AM' | 'PM'
  totalCount: number
  bookedCount: number
  remaining: number
  status: 'AVAILABLE' | 'FULL' | 'STOPPED'
}

export interface AppointmentVO {
  id: number
  appointmentNo: string
  patientId: number
  patientName: string
  patientIdCard: string
  departmentId: number
  departmentName: string
  doctorId: number
  doctorName: string
  doctorTitle: string
  scheduleDate: string
  timeSlot: 'AM' | 'PM'
  status: 'PENDING' | 'CANCELLED' | 'FINISHED'
  notifyStatus: string
  createdAt: string
  cancelledAt?: string
  cancellable: boolean
}
