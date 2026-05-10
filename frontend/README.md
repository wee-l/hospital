# 在线挂号系统 - 前端

基于 **Vue 3 + TypeScript + Vite + Element Plus + Pinia + Vue Router** 实现。

## 启动
```bash
npm install
npm run dev
```
访问 `http://localhost:5173`，开发环境通过 Vite 代理转发到 `http://localhost:8080/api`。

## 目录
```
src
├── api          # 接口封装
├── assets       # 全局样式
├── components   # 组件（如有）
├── router       # 路由
├── stores       # Pinia
├── types        # TS 类型定义
├── utils        # axios 等工具
└── views        # 页面
```

## 主要页面
| 路径 | 说明 |
|---|---|
| `/` | 首页 |
| `/login` `/register` | 登录、注册 |
| `/departments` | 科室列表 |
| `/departments/:id/doctors` | 该科室的医生列表 |
| `/doctors/:id/schedule` | 医生排班/号源选择 |
| `/booking/:scheduleId` | 提交预约 |
| `/booking-success/:id` | 预约成功页 |
| `/appointments` | 我的预约 |
| `/patients` | 就诊人管理 |
| `/admin` | 管理后台（数据统计 + 排班管理） |
