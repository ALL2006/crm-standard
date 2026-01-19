# CRM客户资源管理系统

一个基于 Spring Boot + Vue 的全栈 CRM 客户管理系统。

## ⚠️ 重要：首次使用前请修改配置

**请先修改 `crm-backend/src/main/resources/application.yml` 中的数据库密码：**

```yaml
spring:
  datasource:
    password: YOUR_DATABASE_PASSWORD    # 请修改为你的 MySQL 密码
```

然后执行数据库初始化脚本。

## 项目结构

```
crm-system/
├── crm-backend/          # 后端项目
│   ├── src/
│   │   └── main/
│   │       ├── java/com/crm/
│   │       │   ├── controller/    # 控制器层
│   │       │   ├── service/       # 业务逻辑层
│   │       │   ├── mapper/        # 数据访问层
│   │       │   ├── entity/        # 实体类
│   │       │   ├── dto/           # 数据传输对象
│   │       │   ├── config/        # 配置类
│   │       │   ├── filter/        # 过滤器
│   │       │   ├── exception/     # 异常处理
│   │       │   └── utils/         # 工具类
│   │       └── resources/
│   │           ├── mapper/        # MyBatis XML
│   │           ├── sql/           # 数据库脚本
│   │           └── application.yml
│   └── pom.xml
│
└── crm-frontend/         # 前端项目
    ├── public/
    │   └── index.html
    ├── src/
    │   ├── api/            # API接口
    │   ├── assets/         # 静态资源
    │   ├── components/     # 组件
    │   ├── router/         # 路由配置
    │   ├── store/          # Vuex状态管理
    │   ├── utils/          # 工具函数
    │   ├── views/          # 页面
    │   ├── App.vue
    │   └── main.js
    ├── package.json
    └── vue.config.js
```

## 技术栈

### 后端
- Java 1.8+
- Spring Boot 2.7.18
- MyBatis-Plus 3.5.5
- Spring Security + JWT
- MySQL 5.7+

### 前端
- Vue 2.6
- Vue Router
- Vuex
- Element UI 2.15
- Axios
- ECharts 5.4

## 快速开始

### 1. 数据库初始化

创建数据库并执行初始化脚本：

```bash
mysql -u root -p < crm-backend/src/main/resources/sql/init.sql
```

或手动执行 [init.sql](crm-backend/src/main/resources/sql/init.sql) 中的SQL语句。

默认管理员账号：
- 用户名: `admin`
- 密码: `Admin123`

### 2. 后端启动

修改 [application.yml](crm-backend/src/main/resources/application.yml) 中的数据库连接信息：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/crm_db?useUnicode=true&characterEncoding=utf8&serverTimezone=Asia/Shanghai
    username: root
    password: your_password
```

使用 Maven 启动后端：

```bash
cd crm-backend
mvn clean install
mvn spring-boot:run
```

后端服务将运行在 `http://localhost:8080/api`

### 3. 前端启动

安装依赖并启动前端：

```bash
cd crm-frontend
npm install
npm run serve
```

前端服务将运行在 `http://localhost:8081`

### 4. 访问系统

打开浏览器访问 `http://localhost:8081`，使用管理员账号登录。

## 功能模块

### 1. 数据统计
- 客户数量概览
- 订单统计
- 销售额统计
- 转化率分析
- 客户状态分布图表
- 订单状态分布图表
- 销售趋势图表

### 2. 客户管理
- 客户信息录入
- 客户列表查询
- 客户信息编辑
- 客户状态管理（潜在/意向/成交/流失）
- 客户转移功能

### 3. 跟进记录
- 跟进记录创建
- 跟进历史查看
- 下次跟进提醒
- 跟进结果记录

### 4. 订单管理
- 订单创建
- 订单状态管理
- 订单金额统计
- 成交时间记录

### 5. 用户管理（仅管理员）
- 用户列表查看
- 用户信息编辑
- 用户状态启用/禁用
- 角色分配（管理员/普通用户）

## API 接口

### 认证接口
- `POST /api/auth/login` - 用户登录
- `POST /api/auth/register` - 用户注册
- `GET /api/user/current` - 获取当前用户信息

### 客户接口
- `GET /api/customer/page` - 分页查询客户
- `GET /api/customer/{id}` - 获取客户详情
- `POST /api/customer` - 创建客户
- `PUT /api/customer` - 更新客户
- `DELETE /api/customer/{id}` - 删除客户
- `GET /api/customer/all` - 获取所有客户列表

### 跟进记录接口
- `GET /api/follow/page` - 分页查询跟进记录
- `GET /api/follow/customer/{customerId}` - 获取客户跟进记录
- `POST /api/follow` - 创建跟进记录
- `PUT /api/follow` - 更新跟进记录
- `DELETE /api/follow/{id}` - 删除跟进记录

### 订单接口
- `GET /api/order/page` - 分页查询订单
- `GET /api/order/{id}` - 获取订单详情
- `POST /api/order` - 创建订单
- `PUT /api/order` - 更新订单
- `PUT /api/order/{id}/status` - 更新订单状态
- `DELETE /api/order/{id}` - 删除订单

### 统计接口
- `GET /api/statistics/overview` - 获取统计数据

## 默认配置

- 后端端口: 8080
- 前端端口: 8081
- JWT过期时间: 24小时

## 注意事项

1. 首次运行前请确保MySQL服务已启动
2. 建议使用JDK 1.8及以上版本
3. 前端依赖Node.js 14及以上版本
4. 管理员账号不能被删除
