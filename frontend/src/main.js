import { createApp } from 'vue';
import { createPinia } from 'pinia';
import ElementPlus from 'element-plus';
import 'element-plus/dist/index.css';
import App from './App.vue';
import router from './router';
import './assets/main.css';
const app = createApp(App);
app.use(createPinia());
app.use(router);
app.use(ElementPlus, {
    // Global component size
    size: 'default',
});
app.mount('#app');
// Override Element Plus CSS variables after mount
const style = document.createElement('style');
style.textContent = `
:root {
  --el-color-primary: #0891b2;
  --el-color-primary-light-3: #06b6d4;
  --el-color-primary-light-5: #22d3ee;
  --el-color-primary-light-7: #67e8f9;
  --el-color-primary-light-8: #a5f3fc;
  --el-color-primary-light-9: #ecfeff;
  --el-color-primary-dark-2: #0e7490;
  --el-color-success: #22c55e;
  --el-color-warning: #eab308;
  --el-color-danger: #ef4444;
  --el-color-info: #94a3b8;
  --el-border-radius-base: 10px;
  --el-border-radius-small: 6px;
  --el-border-radius-round: 20px;
  --el-font-size-base: 14px;
  --el-font-size-small: 12px;
  --el-font-size-large: 16px;
  --el-border-color: #e2e8f0;
  --el-border-color-light: #f1f5f9;
  --el-border-color-lighter: #f1f5f9;
  --el-bg-color: #ffffff;
  --el-bg-color-page: #f0f5fa;
  --el-text-color-primary: #0f172a;
  --el-text-color-regular: #475569;
  --el-text-color-secondary: #94a3b8;
  --el-fill-color: #f8fafc;
  --el-fill-color-light: #f1f5f9;
  --el-fill-color-lighter: #f8fafc;
  --el-bg-color-overlay: #ffffff;
  --el-box-shadow: 0 4px 12px rgba(0,0,0,0.06);
  --el-box-shadow-light: 0 1px 2px rgba(0,0,0,0.04);
  --el-box-shadow-lighter: 0 1px 2px rgba(0,0,0,0.03);
}
.el-card {
  border-radius: 14px !important;
  border: 1px solid var(--el-border-color-light) !important;
  box-shadow: 0 1px 2px rgba(0,0,0,0.04) !important;
  transition: box-shadow 0.25s ease, transform 0.25s ease !important;
}
.el-card:hover {
  box-shadow: 0 4px 12px rgba(0,0,0,0.06) !important;
}
.el-button--primary {
  --el-button-bg-color: #0891b2;
  --el-button-border-color: #0891b2;
  --el-button-hover-bg-color: #06b6d4;
  --el-button-hover-border-color: #06b6d4;
  --el-button-active-bg-color: #0e7490;
  --el-button-active-border-color: #0e7490;
}
.el-button--primary.is-plain {
  --el-button-bg-color: #ecfeff;
  --el-button-border-color: #22d3ee;
  --el-button-text-color: #0891b2;
  --el-button-hover-text-color: #ffffff;
}
.el-button--danger {
  --el-button-bg-color: #ef4444;
  --el-button-border-color: #ef4444;
}
.el-button--warning {
  --el-button-bg-color: #f97316;
  --el-button-border-color: #f97316;
}
.el-tag {
  --el-tag-border-radius: 20px;
}
.el-table {
  border-radius: 10px;
  overflow: hidden;
}
.el-table th.el-table__cell {
  background-color: #f8fafc !important;
  color: #475569 !important;
  font-weight: 600;
}
.el-input__wrapper {
  background-color: #f8fafc !important;
  box-shadow: 0 0 0 1px #e2e8f0 inset !important;
  border-radius: 10px !important;
}
.el-input__wrapper:hover {
  box-shadow: 0 0 0 1px #0891b2 inset !important;
}
.el-input__wrapper.is-focus {
  box-shadow: 0 0 0 1px #0891b2 inset !important;
}
.el-page-header__back {
  --el-color-primary: #0891b2;
}
.el-empty__description p {
  color: #94a3b8 !important;
}
`;
document.head.appendChild(style);
