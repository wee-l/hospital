import axios from 'axios';
import { ElMessage } from 'element-plus';
import { useUserStore } from '@/stores/user';
const http = axios.create({
    baseURL: '/appointment/api',
    timeout: 10000
});
http.interceptors.request.use((config) => {
    const userStore = useUserStore();
    if (userStore.token) {
        config.headers.Authorization = `Bearer ${userStore.token}`;
    }
    return config;
});
http.interceptors.response.use((resp) => {
    const body = resp.data;
    if (body && typeof body === 'object' && 'code' in body) {
        if (body.code === 0)
            return body.data;
        ElMessage.error(body.message || '请求失败');
        return Promise.reject(new Error(body.message));
    }
    return body;
}, (err) => {
    if (err.response?.status === 401) {
        ElMessage.error('未登录或登录已失效');
        useUserStore().logout();
        window.location.href = '/appointment/login';
    }
    else {
        const msg = err.response?.data?.message || err.message || '网络错误';
        ElMessage.error(msg);
    }
    return Promise.reject(err);
});
export default http;
