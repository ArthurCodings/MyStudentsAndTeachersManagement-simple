# 🎓 学生信息管理系统

<div align="center">

![Vue](https://img.shields.io/badge/Vue-3.2.38-brightgreen.svg)
![Element Plus](https://img.shields.io/badge/Element%20Plus-2.4.4-blue.svg)
![ECharts](https://img.shields.io/badge/ECharts-5.6.0-red.svg)
![Vite](https://img.shields.io/badge/Vite-3.0.9-purple.svg)
![License](https://img.shields.io/badge/License-MIT-yellow.svg)

一个基于 Vue 3 + Element Plus + ECharts 的现代化学生信息管理系统

[在线演示](#) | [快速开始](#快速开始) | [功能特性](#功能特性) | [技术栈](#技术栈)

</div>

---

## 📖 项目简介

学生信息管理系统是一个功能完善、界面美观的教育管理平台，支持教师端和学生端双重登录模式。系统采用前后端分离架构，前端使用 Vue 3 + Element Plus 构建，提供了丰富的数据可视化和交互体验。

### ✨ 核心亮点

- 🎨 **现代化 UI 设计** - 采用渐变色、毛玻璃效果、流畅动画等现代设计元素
- 📊 **数据可视化** - 集成 ECharts，提供丰富的图表展示
- 🔐 **双端登录** - 支持教师端和学生端独立登录和权限管理
- 📱 **响应式布局** - 完美适配桌面端和移动端
- ⚡ **高性能** - 基于 Vite 构建，开发和生产环境性能优异
- 🎯 **组件化开发** - 采用 Vue 3 Composition API，代码结构清晰

---

## 🚀 快速开始

### 环境要求

- Node.js >= 14.0.0
- npm >= 6.0.0 或 yarn >= 1.22.0

### 安装依赖

```bash
# 克隆项目
git clone <repository-url>

# 进入项目目录
cd MyStudentManage-vue

# 安装依赖
npm install
# 或
yarn install
```

### 开发环境

```bash
# 启动开发服务器
npm run dev

# 访问地址
http://localhost:51234
```

### 生产构建

```bash
# 构建生产版本
npm run build

# 预览生产版本
npm run preview
```

### 代码检查

```bash
# 运行 ESLint 检查并自动修复
npm run lint
```

---

## 📁 项目结构

```
MyStudentManage-vue/
├── public/                  # 静态资源
│   └── favicon.ico
├── src/
│   ├── api/                # API 接口
│   │   ├── class.js       # 班级相关接口
│   │   ├── college.js     # 学院相关接口
│   │   ├── login.js       # 登录接口
│   │   ├── report.js      # 报表接口
│   │   ├── score.js       # 成绩接口
│   │   ├── student.js     # 学生接口
│   │   └── teacher.js     # 教师接口
│   ├── assets/            # 静态资源
│   │   ├── bg1.jpg        # 背景图片
│   │   ├── index.png      # 首页图片
│   │   └── main.css       # 全局样式
│   ├── components/        # 公共组件
│   ├── router/            # 路由配置
│   │   └── index.js
│   ├── utils/             # 工具函数
│   │   └── request.js     # Axios 封装
│   ├── views/             # 教师端页面
│   │   ├── class/         # 班级管理
│   │   ├── college/       # 学院管理
│   │   ├── index/         # 首页
│   │   ├── layout/        # 布局组件
│   │   ├── login/         # 登录页
│   │   ├── report/        # 数据统计
│   │   ├── score/         # 成绩管理
│   │   ├── student/       # 学生管理
│   │   └── teacher/       # 教师管理
│   ├── studentLog/        # 学生端
│   │   ├── api/           # 学生端 API
│   │   ├── utils/         # 学生端工具
│   │   └── views/         # 学生端页面
│   │       ├── class/     # 班级信息
│   │       ├── info/      # 个人信息
│   │       ├── layout/    # 学生端布局
│   │       ├── login/     # 学生登录
│   │       └── score/     # 成绩查询
│   ├── App.vue            # 根组件
│   └── main.js            # 入口文件
├── index.html             # HTML 模板
├── vite.config.js         # Vite 配置
├── package.json           # 项目配置
├── score.json             # 成绩管理 API 文档 (OpenAPI 3.0)
├── student.json           # 学生模块 API 文档 (OpenAPI 3.0)
└── README.md              # 项目文档
```

---

## 🎯 功能特性

### 教师端功能

#### 1. 🏠 系统首页
- 实时时钟显示
- 系统数据统计（学生、教师、班级、学院数量）
- ECharts 数据可视化
  - 饼图：系统数据分布
  - 柱状图：数据概览
- 快速访问入口

#### 2. 👥 班级学生管理
- **班级管理**
  - 班级列表查看
  - 班级信息增删改查
  - 班级状态管理
- **学生管理**
  - 学生信息管理
  - 批量导入/导出
  - 学生档案查询

#### 3. ⚙️ 系统信息管理
- **学院管理**
  - 学院信息维护
  - 学院统计
- **教师管理**
  - 教师信息管理
  - 权限分配

#### 4. 📊 数据统计管理
- **教师信息统计**
  - 教师数据报表
  - 可视化图表
- **学生信息统计**
  - 学生数据分析
  - 多维度统计
- **成绩信息管理**
  - 成绩录入
  - 成绩分析
  - 成绩导出

### 学生端功能

#### 1. 👤 个人信息
- 个人资料查看
- 基本信息展示
- 考勤统计
  - 旷课次数
  - 违纪扣分

#### 2. 🏫 班级信息
- 班级详情查看
- 班主任信息
- 授课科目
- 课程时间

#### 3. 📈 成绩查询
- 成绩列表查看
- 成绩趋势图（ECharts 折线图）
- 各科成绩对比（ECharts 柱状图）
- 成绩统计
  - 最高总分
  - 最高平均分
  - 考试次数
  - 总分趋势

---

## 🛠️ 技术栈

### 核心框架
- **Vue 3.2.38** - 渐进式 JavaScript 框架
- **Vue Router 4.1.5** - 官方路由管理器
- **Vite 3.0.9** - 下一代前端构建工具

### UI 组件库
- **Element Plus 2.4.4** - 基于 Vue 3 的组件库
- **@element-plus/icons-vue 2.3.1** - Element Plus 图标库

### 数据可视化
- **ECharts 5.6.0** - 强大的数据可视化库

### HTTP 请求
- **Axios 1.9.0** - Promise 基于的 HTTP 客户端

### 开发工具
- **ESLint 8.22.0** - 代码质量检查
- **Prettier 2.7.1** - 代码格式化

---

## 🎨 设计特色

### 1. 登录页面
- **渐变背景** - 紫色/绿色渐变，视觉冲击力强
- **动态装饰** - 浮动圆圈动画效果
- **玻璃态卡片** - 毛玻璃效果（backdrop-filter）
- **表单切换动画** - 教师/学生登录平滑切换
- **响应式设计** - 完美适配各种屏幕尺寸

### 2. 系统布局
- **现代化顶栏**
  - 紫色渐变背景
  - Logo + 系统标题
  - 用户头像展示
  - 圆形操作按钮
- **侧边栏菜单**
  - 圆角菜单项
  - 渐变色激活状态
  - 图标 + 文字布局
- **主内容区**
  - 浅灰色背景
  - 卡片式布局

### 3. 数据展示
- **统计卡片**
  - 渐变色图标
  - 大数字展示
  - 悬停动画
- **图表可视化**
  - 饼图、柱状图、折线图
  - 渐变色配色
  - 交互式图表

### 4. 动画效果
- **页面加载动画** - 淡入、滑入效果
- **悬停动画** - 上浮、缩放、阴影变化
- **过渡动画** - 平滑的页面切换

---

## 🔧 配置说明

### Vite 配置

```javascript
// vite.config.js
export default defineConfig({
  plugins: [vue()],
  resolve: {
    alias: {
      '@': fileURLToPath(new URL('./src', import.meta.url))
    }
  },
  server: {
    port: 51234,  // 开发服务器端口
    proxy: {
      '/api': {
        target: 'http://localhost:8080',  // 后端 API 地址
        secure: false,
        changeOrigin: true,
        rewrite: (path) => path.replace(/^\/api/, '')
      }
    }
  }
})
```

### 路由配置

系统采用前端路由，主要路由包括：

**教师端路由：**
- `/login` - 登录页
- `/` - 系统首页
- `/class` - 班级管理
- `/stu` - 学生管理
- `/college` - 学院管理
- `/teacher` - 教师管理
- `/teaReport` - 教师统计
- `/stuReport` - 学生统计
- `/score` - 成绩管理

**学生端路由：**
- `/student/login` - 学生登录
- `/student` - 学生首页
- `/student/info` - 个人信息
- `/student/class` - 班级信息
- `/student/score` - 成绩查询

---

## 📡 API 接口

### 📄 API 文档文件

项目根目录包含两个 OpenAPI 3.0 格式的 API 文档文件，可直接导入到 **Apifox** 进行接口测试和管理：

#### 1. `score.json` - 成绩管理模块 API 文档
- **文件位置**: 项目根目录 `/score.json`
- **文档内容**: 成绩管理相关的所有接口
  - 教师端成绩管理（增删改查）
  - 学生端成绩查询
  - 分页查询、条件筛选
  - 批量删除
- **接口数量**: 5 个接口

#### 2. `student.json` - 学生模块 API 文档
- **文件位置**: 项目根目录 `/student.json`
- **文档内容**: 学生相关的所有接口
  - 学生登录认证
  - 学生个人信息查询
  - 学生班级信息查询
- **接口数量**: 3 个接口

### 🔧 导入到 Apifox

#### 方法一：通过文件导入
1. 打开 **Apifox** 客户端
2. 选择项目 → **导入** → **OpenAPI**
3. 选择文件导入方式
4. 选择 `score.json` 或 `student.json` 文件
5. 点击 **导入** 完成

#### 方法二：通过 URL 导入（如果文件托管在服务器）
1. 打开 **Apifox** 客户端
2. 选择项目 → **导入** → **OpenAPI**
3. 选择 **URL 导入**
4. 输入文件 URL 地址
5. 点击 **导入** 完成

#### 导入后的优势
- ✅ 自动生成接口文档
- ✅ 支持接口测试和调试
- ✅ 自动生成 Mock 数据
- ✅ 支持接口用例管理
- ✅ 支持团队协作

### 后端要求

后端需要提供以下接口（基于 RESTful 规范）：

#### 认证接口
- `POST /login` - 教师登录
- `POST /student/login` - 学生登录（详见 `student.json`）

#### 教师端接口
- `GET /college/count` - 获取学院数量
- `GET /teacher/count` - 获取教师数量
- `GET /student/count` - 获取学生数量
- `GET /class/count` - 获取班级数量
- `GET /class` - 获取班级列表
- `POST /class` - 创建班级
- `PUT /class` - 更新班级
- `DELETE /class/:id` - 删除班级
- `GET /student` - 获取学生列表
- `POST /student` - 创建学生
- `PUT /student` - 更新学生
- `DELETE /student/:id` - 删除学生

#### 成绩管理接口（详见 `score.json`）
**教师端：**
- `GET /score` - 分页查询成绩列表（支持多条件筛选）
- `GET /score/{id}` - 根据ID查询成绩详情
- `POST /score` - 新增成绩信息
- `PUT /score` - 更新成绩信息
- `DELETE /score?ids={id1,id2}` - 批量删除成绩

**学生端：**
- `GET /student/scores` - 获取学生个人成绩列表

#### 学生端接口（详见 `student.json`）
- `GET /student/info` - 获取学生个人信息
- `GET /student/class` - 获取学生班级信息
- `GET /student/scores` - 获取学生成绩列表（详见 `score.json`）

### 接口响应格式

```javascript
// 成功响应
{
  "code": 1,
  "msg": "操作成功",
  "data": { /* 数据 */ }
}

// 失败响应
{
  "code": 0,
  "msg": "错误信息",
  "data": null
}
```

---

## 🔐 权限管理

### Token 存储

系统使用 localStorage 存储用户认证信息：

- **教师端** - `localStorage.getItem('token')`
- **学生端** - `localStorage.getItem('studentToken')`

### 路由守卫

建议在 `router/index.js` 中添加路由守卫：

```javascript
router.beforeEach((to, from, next) => {
  const token = localStorage.getItem('token')
  const studentToken = localStorage.getItem('studentToken')
  
  if (to.path.startsWith('/student')) {
    // 学生端路由
    if (!studentToken && to.path !== '/student/login') {
      next('/student/login')
    } else {
      next()
    }
  } else {
    // 教师端路由
    if (!token && to.path !== '/login') {
      next('/login')
    } else {
      next()
    }
  }
})
```

---

## 🎓 开发指南

### 添加新页面

1. 在 `src/views/` 下创建页面组件
2. 在 `src/router/index.js` 中添加路由
3. 在侧边栏菜单中添加入口

### 添加新接口

1. 在 `src/api/` 下创建或修改接口文件
2. 使用封装的 `request` 方法发起请求

```javascript
// src/api/example.js
import request from '@/utils/request'

export const getExampleList = () => {
  return request.get('/example/list')
}

export const createExample = (data) => {
  return request.post('/example', data)
}
```

### 使用 ECharts

```javascript
import * as echarts from 'echarts'

const chartRef = ref(null)
let chart = null

onMounted(() => {
  chart = echarts.init(chartRef.value)
  
  const option = {
    // ECharts 配置
  }
  
  chart.setOption(option)
})

onBeforeUnmount(() => {
  chart?.dispose()
})
```

---

## 📚 API 文档说明

### OpenAPI 3.0 文档

项目提供了两个完整的 OpenAPI 3.0 格式的 API 文档文件，符合 OpenAPI 3.0.1 规范：

#### 文档特点

1. **标准化格式**
   - 符合 OpenAPI 3.0.1 规范
   - 包含完整的接口定义、参数说明、响应示例
   - 支持多种认证方式（JWT Token）

2. **详细的内容**
   - 每个接口都有详细的描述和说明
   - 包含请求参数、响应格式、错误码说明
   - 提供完整的请求/响应示例

3. **工具兼容性**
   - ✅ **Apifox** - 完美支持（推荐）
   - ✅ **Postman** - 支持导入
   - ✅ **Swagger UI** - 支持在线查看
   - ✅ **Insomnia** - 支持导入
   - ✅ **其他 OpenAPI 兼容工具**

#### 文档结构

**`score.json` 包含：**
- 成绩管理模块的所有接口
- 教师端成绩增删改查
- 学生端成绩查询
- 完整的数据模型定义（Score、Result）

**`student.json` 包含：**
- 学生认证接口（登录）
- 学生信息查询接口
- 班级信息查询接口
- 完整的数据模型定义（Student、Class、Result）

#### 使用建议

1. **开发阶段**
   - 导入到 Apifox 进行接口测试
   - 使用 Mock 功能进行前端开发
   - 与后端开发人员共享接口规范

2. **测试阶段**
   - 使用 Apifox 的自动化测试功能
   - 创建接口测试用例
   - 进行回归测试

3. **文档维护**
   - 接口变更时同步更新 JSON 文件
   - 保持文档与后端接口的一致性
   - 定期审查和更新文档

#### 文档更新

当后端接口发生变化时，请同步更新对应的 JSON 文件：

1. 修改接口路径、参数或响应格式
2. 更新示例数据
3. 更新接口描述
4. 重新导入到 Apifox 同步更新

---

## 🐛 常见问题

### 1. 端口被占用

修改 `vite.config.js` 中的 `server.port` 配置。

### 2. 跨域问题

确保 `vite.config.js` 中的 `proxy` 配置正确，target 指向后端地址。

### 3. ECharts 图表不显示

- 确保容器有明确的宽高
- 检查数据格式是否正确
- 在窗口 resize 时调用 `chart.resize()`

### 4. 路由跳转失败

检查路由配置和路由守卫逻辑。

### 5. API 文档导入失败

**问题**: 导入 `score.json` 或 `student.json` 到 Apifox 时失败

**解决方案**:
- 确保文件格式为有效的 JSON
- 检查文件编码为 UTF-8
- 确认 Apifox 版本支持 OpenAPI 3.0
- 尝试使用 Apifox 的"导入" → "OpenAPI" → "文件导入"功能
- 如果文件较大，可以尝试分模块导入

---

## 📝 待优化功能

- [ ] 添加用户权限细分
- [ ] 实现数据导入导出功能
- [ ] 添加消息通知系统
- [ ] 实现在线聊天功能
- [ ] 添加主题切换功能
- [ ] 优化移动端体验
- [ ] 添加单元测试
- [ ] 实现 PWA 支持

---

## 🤝 贡献指南

欢迎提交 Issue 和 Pull Request！

1. Fork 本仓库
2. 创建特性分支 (`git checkout -b feature/AmazingFeature`)
3. 提交更改 (`git commit -m 'Add some AmazingFeature'`)
4. 推送到分支 (`git push origin feature/AmazingFeature`)
5. 开启 Pull Request

---

## 📄 开源协议

本项目采用 [MIT](LICENSE) 协议开源。

---

## 👨‍💻 作者

**Your Name**

- GitHub: [@yourusername](https://github.com/yourusername)
- Email: your.email@example.com

---

## 🙏 致谢

- [Vue.js](https://vuejs.org/)
- [Element Plus](https://element-plus.org/)
- [ECharts](https://echarts.apache.org/)
- [Vite](https://vitejs.dev/)

---

## 📸 项目截图

### 登录页面
![登录页面](./screenshots/login.png)

### 系统首页
![系统首页](./screenshots/dashboard.png)

### 学生管理
![学生管理](./screenshots/student.png)

### 成绩查询
![成绩查询](./screenshots/score.png)

---

<div align="center">

**如果这个项目对你有帮助，请给一个 ⭐️ Star！**

Made with ❤️ by [Your Name]

</div>
