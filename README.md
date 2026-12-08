# 重写苍穹外卖（rewrite-takeout）

基于黑马程序员《苍穹外卖》课程业务场景的外卖点餐系统重写项目。

**后端全部由本人独立手写实现**：仅参照课程的接口文档、需求文档与成品演示效果，不看课程源码，从零设计模块划分、表结构映射与业务逻辑；前端基于课程提供的工程进行二次开发与联调。

**在线演示**：<https://takeout.sssky.top/>

## 项目结构

```
├── sky-backend/                        # 后端（本人独立实现，Maven 多模块）
│   ├── sky-admin/                      # 启动模块：Controller、配置、拦截器
│   ├── sky-system/                     # 业务模块：Service、Mapper、WebSocket、定时任务
│   └── sky-common/                     # 公共模块：工具类、异常、常量、配置属性
├── project-sky-admin-vue-ts/           # 商家管理端（Vue2 + TypeScript + Element UI）
├── sky-frontend-user/                  # 用户端小程序（uni-app）
├── mp-weixin/                          # 小程序编译产物
└── 数据库/sky_take_out.sql             # 建库脚本
```

## 技术栈

### 后端

| 技术 | 版本 | 用途 |
|---|---|---|
| Java | 17 | 开发语言 |
| Spring Boot | 3.5.7 | 基础框架 |
| MyBatis-Plus | 3.x | ORM，配合 PageHelper 分页 |
| MySQL | 8.x | 数据存储 |
| Redis + Spring Cache | - | 缓存（菜品/套餐/分类，JSON 序列化保留类型） |
| Sa-Token + JWT | 1.45.0 | 管理端/用户端双令牌认证 |
| WebSocket | - | 来单提醒、用户催单实时推送 |
| Spring Scheduling | - | 超时订单自动取消、派送中订单定时完结 |
| Apache POI | - | 运营数据 Excel 报表导出 |
| 阿里云 OSS | - | 菜品图片存储（V4 签名） |
| Knife4j (OpenAPI3) | 4.4.0 | 接口文档 |

### 前端

- 商家管理端：Vue2 + TypeScript + Element UI + ECharts
- 用户端：uni-app 微信小程序

## 功能清单

**商家管理端**
- 员工管理、分类管理、菜品管理（含口味）、套餐管理
- 订单管理（接单/拒单/取消/派送/完成）、来单语音提醒
- 工作台、数据统计（营业额/用户/订单/销量 Top10）、Excel 报表导出
- 店铺营业状态设置

**用户端小程序**
- 微信登录（jscode2session）
- 菜品/套餐浏览（Spring Cache 缓存）、购物车、地址簿
- 下单、支付、历史订单、再来一单、催单（WebSocket 推送商家端）

## 快速开始

### 1. 准备环境

JDK 17、Maven 3.6+、MySQL 8、Redis

```bash
# 导入数据库
mysql -u root -p < 数据库/sky_take_out.sql
```

### 2. 配置文件（含密钥，不入库）

仓库中所有敏感配置均以 `.example` 模板提供，复制后去掉后缀并填写真实值：

```bash
# 后端
cd sky-backend/sky-admin/src/main/resources
cp application-dev.yml.example application-dev.yml   # 填 MySQL/Redis/JWT/OSS/微信配置

# 小程序前端
cp sky-frontend-user/manifest.json.example sky-frontend-user/manifest.json
cp mp-weixin/project.config.json.example mp-weixin/project.config.json
```

`application-dev.yml`、`application-pro.yml` 及小程序配置本体均已加入 `.gitignore`，不会被提交。

### 3. 启动后端

```bash
cd sky-backend
mvn spring-boot:run -pl sky-admin
# 或 IDE 运行 com.sky.SkyApplication，默认 dev 环境，端口 8080
```

接口文档：`http://localhost:8080/doc.html`

生产环境使用 `--spring.profiles.active=pro`（端口 8010）。

### 4. 启动前端

```bash
# 商家管理端
cd project-sky-admin-vue-ts
npm install && npm run serve

# 用户端：HBuilderX 导入 sky-frontend-user，运行到微信开发者工具
```

## 实现亮点

- **独立多模块设计**：admin / system / common 职责分离，公共校验器（主键/外键）统一在 Controller 与 Service 层做业务校验
- **双端认证体系**：管理端与用户端独立的 JWT 密钥、TTL 与请求头，互不干扰
- **缓存一致性**：菜品/套餐变更时精确清理对应缓存，Redis 序列化采用 JSON + 类型保留，避免反序列化丢类型
- **实时订单通知**：WebSocket 长连接推送来单提醒与催单，商家端语音播报
- **配置安全**：所有密钥外置于不入库的 profile 配置，代码零硬编码

## 声明

本项目为个人学习作品，业务场景与前端素材来源于黑马程序员《苍穹外卖》课程，后端代码为本人独立编写，仅用于学习交流。
