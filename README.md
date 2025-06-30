# dheeShop 电商平台

基于Spring Boot 3和Vue 3构建的全栈电商系统，包含用户端和管理后台。

## 技术栈

### 后端
- Spring Boot 3.3.1
- MyBatis 3.0.3 + PageHelper
- Spring Security 6 + JWT
- MySQL 8.0.31
- Swagger API文档

### 前端
- Vue 3 + Vite
- Element Plus
- Pinia状态管理
- Axios HTTP客户端


## 功能模块

### 用户端(待开发)
- 用户注册/登录(JWT认证)
- 商品浏览与搜索
- 购物车管理
- 订单管理
- 个人中心

### 管理后台
- 管理员登录(基于角色权限)
- 用户管理
- 商品管理
- 分类管理
- 订单管理
- 数据统计看板

## 项目结构



# dheeShop 项目结构

```
dheeShop/
├── 📁 dhee-shop-frontend/                 # 前端Vue项目
│   ├── 📁 src/
│   │   ├── 📁 views/                      # 页面组件
│   │   │   ├── 📁 user/                   # 用户端页面(待开发)
│   │   │   └── 📁 admin/                  # 管理后台页面
│   │   ├── 📁 router/                     # 路由配置
│   │   └── 📁 util/                       # 工具类
│   └── 📄 package.json
│
├── 📁 src/main/java/com/yuntian/          # 后端Java代码
│   ├── 📁 annotation/                     # 注解类
│   ├── 📁 aspect/                         # 切面类
│   ├── 📁 config/                         # 配置类
│   ├── 📁 context/                        # 上下文类
│   ├── 📁 controller/                     # 控制器
│   │   ├── 📁 admin/                      # 管理端API
│   │   └── 📁 user/                       # 用户端API
│   ├── 📁 Dto/                            # 数据传输对象
│   ├── 📁 entity/                         # 实体类
│   ├── 📁 exception/                      # 异常类
│   ├── 📁 filter/                         # 过滤器
│   ├── 📁 Handler/                        # 处理器
│   ├── 📁 mapper/                         # MyBatis映射
│   ├── 📁 properties/                     # 配置属性
│   ├── 📁 result/                         # 响应结果
│   ├── 📁 serialize/                      # 序列化类
│   ├── 📁 service/                        # 业务逻辑
│   ├── 📁 util/                           # 工具类
│   ├── 📁 Vo/                             # 视图对象
│   └── 📄 DheeShopApplication.java        # 启动类
│
├── 📁 src/main/resources/                 # 资源文件
│   ├── 📁 mapper/                         # XML映射文件
│   ├── 📁 datasourse/                     # 数据库文件
│   └── 📄 application.yml                 # 应用配置
│
└── 📄 pom.xml                             # Maven配置文件
```






## 快速开始

### 后端启动
1. 确保已安装JDK 17+和MySQL
2. 创建数据库并修改`application.yml`配置
3. 运行主类`DheeShopApplication`

```bash
mvn spring-boot:run
```

### 前端启动
1. 确保已安装Node.js 16+
2. 安装依赖
3. 运行开发服务器
```bash
cd dhee-shop-frontend
```
```bash
npm install
````
```bash
npm run dev
```

### 后端地址
http://localhost:5173/admin/login

### API文档
访问`URL_ADDRESS访问`http://localhost:8085/swagger-ui.html
`查看API文档

