# 在线挂号系统

完整的医院在线挂号系统示例，包含：
- **Spring Boot 3 + JPA + MySQL + JWT** 后端
- **Vue 3 + TypeScript + Vite + Element Plus + Pinia** 前端
- 完整的数据库脚本与文档

## 项目结构
```
appointment/
├── backend/       # 后端
├── frontend/      # 前端
├── docs/          # API 文档、数据库设计、业务流程说明
└── REQUIREMENTS.md
```

## 快速开始

### 1. 准备数据库
```bash
mysql -uroot -p < backend/db/schema.sql
mysql -uroot -p < backend/db/data.sql
```

### 2. 启动后端
```bash
cd backend
# 修改 src/main/resources/application.yml 中的 datasource 账号密码
mvn spring-boot:run
# 服务在 http://localhost:8080/api
```

### 3. 启动前端
```bash
cd frontend
npm install
npm run dev
# 访问 http://localhost:5173
```

## 默认账号
| 角色 | 账号 | 密码 |
|---|---|---|
| 管理员 | 13800000000 | 123456 |
| 患者 | 13900000001 | 123456 |

## 文档
- [API 文档](docs/API文档.md)
- [数据库设计](docs/数据库设计.md)
- [业务流程说明](docs/业务流程说明.md)

## 核心能力清单
- [x] 患者注册/登录（手机号或邮箱）
- [x] 就诊人增删改查
- [x] 科室、医生、排班浏览
- [x] 挂号预约（同就诊人同科室同日仅可预约一次）
- [x] 30 分钟内可取消预约
- [x] 我的预约列表与状态展示
- [x] 管理员排班维护
- [x] 数据统计：每日预约量 + 科室排行
- [x] 科室/医生搜索
- [x] 预约成功模拟通知
