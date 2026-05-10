import { defineStore } from 'pinia';
import { ref } from 'vue';
export const useUserStore = defineStore('user', () => {
    const token = ref(localStorage.getItem('token') || '');
    const userId = ref(Number(localStorage.getItem('userId') || 0));
    const nickname = ref(localStorage.getItem('nickname') || '');
    const role = ref(localStorage.getItem('role') || '');
    const setLogin = (data) => {
        token.value = data.token;
        userId.value = data.userId;
        nickname.value = data.nickname;
        role.value = data.role;
        localStorage.setItem('token', data.token);
        localStorage.setItem('userId', String(data.userId));
        localStorage.setItem('nickname', data.nickname);
        localStorage.setItem('role', data.role);
    };
    const logout = () => {
        token.value = '';
        userId.value = 0;
        nickname.value = '';
        role.value = '';
        localStorage.removeItem('token');
        localStorage.removeItem('userId');
        localStorage.removeItem('nickname');
        localStorage.removeItem('role');
    };
    return { token, userId, nickname, role, setLogin, logout };
});
