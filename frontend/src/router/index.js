import { createRouter, createWebHistory } from 'vue-router';
import { useUserStore } from '@/stores/user';
const router = createRouter({
    history: createWebHistory('/appointment/'),
    routes: [
        { path: '/', name: 'home', component: () => import('@/views/Home.vue') },
        { path: '/login', name: 'login', component: () => import('@/views/Login.vue') },
        { path: '/register', name: 'register', component: () => import('@/views/Register.vue') },
        { path: '/departments', name: 'departments', component: () => import('@/views/Departments.vue') },
        { path: '/departments/:id/doctors', name: 'doctors', component: () => import('@/views/Doctors.vue') },
        { path: '/doctors/:id/schedule', name: 'schedule', component: () => import('@/views/Schedule.vue'), meta: { requiresAuth: true } },
        { path: '/booking/:scheduleId', name: 'booking', component: () => import('@/views/Booking.vue'), meta: { requiresAuth: true } },
        { path: '/booking-success/:id', name: 'booking-success', component: () => import('@/views/BookingSuccess.vue'), meta: { requiresAuth: true } },
        { path: '/appointments', name: 'appointments', component: () => import('@/views/Appointments.vue'), meta: { requiresAuth: true } },
        { path: '/patients', name: 'patients', component: () => import('@/views/Patients.vue'), meta: { requiresAuth: true } },
        { path: '/admin', name: 'admin', component: () => import('@/views/Admin.vue'), meta: { requiresAuth: true, requiresAdmin: true } }
    ]
});
router.beforeEach((to, _from, next) => {
    const u = useUserStore();
    if (to.meta.requiresAuth && !u.token) {
        next({ path: '/login', query: { redirect: to.fullPath } });
    }
    else if (to.meta.requiresAdmin && u.role !== 'ADMIN') {
        next('/');
    }
    else {
        next();
    }
});
export default router;
