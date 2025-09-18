# CUGCTF Frontend

中国地质大学CTF平台前端项目

## 技术栈

- Vue 3
- Vite
- Element Plus
- Pinia
- Vue Router
- Axios

## 开发环境要求

- Node.js >= 16.0.0
- npm >= 8.0.0

## 安装依赖

```bash
npm install
```

## 开发

```bash
npm run dev
```

## 构建

```bash
npm run build
```

## 预览

```bash
npm run preview
```

## 项目结构

```
src/
├── api/           # API接口
├── components/    # 公共组件
├── layout/        # 布局组件
├── router/        # 路由配置
├── stores/        # Pinia状态管理
├── utils/         # 工具函数
└── views/         # 页面组件
```

## 环境配置

开发环境会自动代理API请求到后端服务器：
- API请求: `http://123.60.40.72:8001`
- WebSocket: `ws://123.60.40.72:8001`
