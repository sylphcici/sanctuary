# 高校心理评估系统 (Psychological-Assessment)

一款基于 SpringBoot + LayUI 的全栈心理健康管理平台，涵盖量表测评、档案管理与咨询互动。

## 🛠 技术栈
- **后端**: SpringBoot, MyBatis, MySQL, Druid, MD5加密
- **前端**: LayUI, jQuery, AJAX, ECharts (数据可视化)
- **部署**: Linux (CentOS), Xshell

## 🚀 核心功能
- **专业测评**: 集成 SCL-90 量表，支持自动计分、因子分析并生成可视化心理报告。
- **咨询互动**: 实现学生与心理老师的私密留言系统，支持即时状态更新与回复。
- **档案管理**: 建立学生心理状态追踪数据库，支持多维度模糊搜索与权限隔离。
- **心情日记**: 提供个人情绪记录模块，具备完整的 CRUD 功能。

## ⚡ 核心亮点与难点
- **计分逻辑**: 封装 SCL-90 正则解析引擎，实现 90 道题到 9 大因子的精准逻辑映射。
- **权限安全**: 基于 SpringMVC 拦截器实现登录鉴权与资源保护，使用 MD5 盐值加密保障数据隐私。
- **性能优化**: 配置 Druid 连接池优化连接复用，封装 Result 统一结果集规范前后端数据交互。
- **云端部署**: 独立完成 Linux 环境搭建与项目部署，实现公网稳定访问。

## 📂 项目结构
- `src/main/java`: 核心业务逻辑 (Controller/Service/Mapper)
- `src/main/resources`: 数据库配置及静态资源 (LayUI/JS/CSS)
- `sql/`: 数据库初始化脚本
