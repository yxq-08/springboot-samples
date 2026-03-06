```
# 系统健康检查接口规格文档

## 1. 核心目标
- 提供服务健康状态检查接口，快速获取应用基础信息和运行状态。

## 2. 业务规则
- 接口路径：GET /api/health
- 无请求参数
- 返回字段：
  - appName：应用名称（springboot-hello）
  - version：应用版本（1.0.0）
  - serverTime：当前服务器时间（yyyy-MM-dd HH:mm:ss）
  - status：运行状态（UP/DOWN）

## 3. 技术约束
- 统一返回类型：ResultVO<HealthVO>
- 时间格式：yyyy-MM-dd HH:mm:ss
- 多环境配置（dev/test/prod）

## 4. 输入输出
### 4.1 输入
- 无

### 4.2 输出
```json
{
  "code": 200,
  "msg": "success",
  "data": {
    "appName": "springboot-hello",
    "version": "1.0.0",
    "serverTime": "2026-03-06 15:30:00",
    "status": "UP"
  }
}
```

