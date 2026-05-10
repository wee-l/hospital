# API 文档

> 基础地址：`http://localhost:8080/api`
>
> 所有响应均为统一结构：
>
> ```json
> { "code": 0, "message": "success", "data": ... }
> ```
>
> 鉴权：除 `/auth/**`、`/departments/**`、`/doctors/**`、`/schedules/**` 外，其余接口需在请求头携带 `Authorization: Bearer <token>`。

---

## 1. 鉴权 Auth

### 1.1 注册
- **POST** `/auth/register`
- Body：
  ```json
  { "phone": "13900001111", "email": "x@x.com", "password": "123456", "nickname": "小明" }
  ```
  `phone` / `email` 二选一即可。
- Response data：
  ```json
  { "token": "xxx", "userId": 5, "nickname": "小明", "role": "PATIENT" }
  ```

### 1.2 登录
- **POST** `/auth/login`
- Body：
  ```json
  { "account": "13900001111", "password": "123456" }
  ```
  `account` 可填手机号或邮箱。
- 成功返回与注册一致。

---

## 2. 科室 Departments

### 2.1 科室列表 / 搜索
- **GET** `/departments?keyword=内`
- Response data：
  ```json
  [{ "id": 1, "name": "内科", "description": "...", "sortOrder": 1 }]
  ```

---

## 3. 医生 Doctors

### 3.1 按科室获取
- **GET** `/doctors?departmentId=1`

### 3.2 按姓名搜索
- **GET** `/doctors?keyword=王`

### 3.3 医生详情
- **GET** `/doctors/{id}`

---

## 4. 排班 Schedules

### 4.1 医生未来 N 天排班
- **GET** `/schedules?doctorId=1&days=7`
- Response data：
  ```json
  [{
    "id": 10, "doctorId": 1, "doctorName": "王伟", "doctorTitle": "主任医师",
    "scheduleDate": "2026-05-08", "timeSlot": "AM",
    "totalCount": 12, "bookedCount": 3, "remaining": 9, "status": "AVAILABLE"
  }]
  ```

---

## 5. 就诊人 Patients（需登录）

| Method | Path | 说明 |
|---|---|---|
| GET    | `/patients`        | 我的就诊人列表 |
| POST   | `/patients`        | 添加就诊人 |
| PUT    | `/patients/{id}`   | 修改 |
| DELETE | `/patients/{id}`   | 删除 |

POST/PUT body：
```json
{ "name": "张三", "idCard": "11010119900101xxxx", "phone": "13900001111", "gender": "男" }
```

---

## 6. 预约 Appointments（需登录）

### 6.1 提交预约
- **POST** `/appointments`
- Body：
  ```json
  { "scheduleId": 10, "patientId": 1 }
  ```
- 返回完整预约信息（含 `appointmentNo`）。

### 6.2 我的预约
- **GET** `/appointments`

### 6.3 预约详情
- **GET** `/appointments/{id}`

### 6.4 取消预约（30 分钟内）
- **POST** `/appointments/{id}/cancel`

预约对象字段说明：

| 字段 | 含义 |
|---|---|
| `appointmentNo` | 预约号（全局唯一） |
| `status` | `PENDING` 待就诊 / `CANCELLED` 已取消 / `FINISHED` 已完成 |
| `notifyStatus` | `NOT_SENT` / `SENT` 通知状态 |
| `cancellable` | 当前是否可被取消（30 分钟内 + 状态为 PENDING） |

---

## 7. 管理端 Admin（仅 ADMIN 角色）

### 7.1 排班维护（新增/修改）
- **POST** `/admin/schedules`
- Body：
  ```json
  {
    "doctorId": 1, "scheduleDate": "2026-05-15",
    "timeSlot": "AM", "totalCount": 15, "status": "AVAILABLE"
  }
  ```

### 7.2 每日预约量
- **GET** `/admin/stats/daily?date=2026-05-08`

### 7.3 科室预约量排行
- **GET** `/admin/stats/department`

---

## 错误码

| code | HTTP Status | 含义 |
|------|-------------|------|
| 0    | 200         | 成功 |
| 400  | 400         | 参数校验失败或业务规则拒绝（如排班不存在、就诊人不属于当前账号、号源已约满、同天重复预约、超过取消时限） |
| 401  | 401         | 未登录或 Token 过期（前端会自动跳转到登录页） |
| 403  | 403         | 权限不足（普通用户访问管理员接口） |
| 500  | 500         | 服务器内部错误 |

### 常见业务错误消息

| 场景 | 错误消息 |
|------|----------|
| 排班不存在 | `"号源不存在"` |
| 排班已停诊 | `"该号源已停诊"` |
| 号源约满 | `"号源已约满"` |
| 就诊人非本人 | `"就诊人不属于当前账号"` |
| 同天重复预约 | `"该就诊人当天已预约本科室"` |
| 超过取消时限 | `"超过30分钟，已无法取消"` |
| 预约已取消/已完成 | `"该预约已不可取消"` |
