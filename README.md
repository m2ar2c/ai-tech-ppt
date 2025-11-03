# 欠税总览分析系统

本仓库基于 `tax_arrearage` 数据表构建了一个前后端分离的欠税分析系统，满足以下业务场景：

- 首页展示欠税统计总览信息
- 以卡片形式呈现三个核心统计维度，并支持点击跳转查看详情
  - 欠税金额超过 100 万的纳税人
  - 按纳税人状态的统计分析
  - 按征收项目的统计分析
- 详细页提供筛选维度下的纳税人明细列表

## 技术栈

- **前端**：Vue 2 + Element UI + Axios
- **后端**：Spring Boot + MyBatis
- **数据库**：MySQL（默认连接 `localhost:3308/ry-vue`）

## 后端服务

后端代码位于 [`backend`](./backend) 目录中，核心配置如下：

- 默认监听端口：`8080`
- 数据库连接信息可在 [`application.yml`](./backend/src/main/resources/application.yml) 中调整
- 默认字段映射：
  - 纳税人名称 → `纳税人名称`
  - 纳税人状态 → `纳税人状态`
  - 征收项目 → `征收项目`
  - 欠税金额 → `应补(退)税额`
  如数据库字段命名与默认值不一致，可通过 `tax-arrearage.columns` 配置项进行修改，系统会自动为列名添加反引号以支持中文或特殊字符。

### 运行后端

```bash
cd backend
mvn spring-boot:run
```

常用接口说明：

| 接口 | 说明 |
| ---- | ---- |
| `GET /api/dashboard/overview` | 首页总览统计（含状态与征收项目聚合数据） |
| `GET /api/dashboard/over-million` | 欠税金额 ≥ 100 万的纳税人列表 |
| `GET /api/dashboard/status` | 按纳税人状态聚合统计 |
| `GET /api/dashboard/items` | 按征收项目聚合统计 |
| `GET /api/dashboard/status/{status}` | 指定状态下的纳税人明细 |
| `GET /api/dashboard/items/{item}` | 指定征收项目下的纳税人明细 |

## 前端应用

前端代码位于 [`frontend`](./frontend) 目录，使用 Vue CLI 构建。开发环境下会通过代理将 `/api` 请求转发至 `http://localhost:8080`。

### 运行前端

```bash
cd frontend
npm install
npm run serve
```

开发服务器默认监听端口 `8081`，可在 [`vue.config.js`](./frontend/vue.config.js) 中修改。

## 数据库要求

- 数据库：MySQL
- 数据库名称：`ry-vue`
- 表名：`tax_arrearage`
- 系统严格依赖表内既有字段，**不会新增或修改数据表结构**
- 欠税金额对应字段必须为 `应补(退)税额`

确保数据库中已有必要的样例数据后即可完成全流程验证。
