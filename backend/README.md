# 在线挂号系统 - 后端

基于 **Spring Boot 3 + Spring Security + JPA + MySQL + JWT** 实现。

## 环境
- JDK 17+
- Maven 3.6+
- MySQL 8.x

## 启动步骤
1. 创建数据库并导入数据
   ```bash
   mysql -uroot -p < db/schema.sql
   mysql -uroot -p < db/data.sql
   ```
2. 修改 `src/main/resources/application.yml` 中的数据库账号密码。
3. 启动：
   ```bash
   mvn spring-boot:run
   ```
4. 服务监听 `http://localhost:8080/api`。

## 默认账号
| 角色 | 账号 (手机号) | 密码 |
|---|---|---|
| 管理员 | 13800000000 | 123456 |
| 患者1 | 13900000001 | 123456 |
| 患者2 | 13900000002 | 123456 |

## 模块结构
```
com.hospital.appointment
├── config        # SecurityConfig CORS、JWT 接入
├── controller    # REST 控制器
├── dto           # 入参/出参对象
├── entity        # JPA 实体
├── repository    # Spring Data JPA Repository
├── service       # 业务逻辑
├── security      # JwtUtil / 过滤器 / 当前用户
├── exception     # 全局异常 & 业务异常
└── common        # 统一响应 ApiResponse
```

## 关键业务点
- **悲观锁防超卖**：预约时使用 `SELECT ... FOR UPDATE` 锁住排班行。
- **同一就诊人同一科室同一天只能预约一次**：DB 索引 + 业务校验。
- **30 分钟取消窗口**：取消时校验 `created_at` 与当前时间差。
- **角色权限**：`/admin/**` 仅 `ADMIN` 角色可访问。

详见 `docs/API文档.md`。
