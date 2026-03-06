```
# Hello 接口规格文档

## 1. 核心目标
- 开发一个 Hello 接口，返回统一格式的欢迎信息，用于验证 Spring Boot 项目的基本配置是否正确，为后续接口开发奠定基础。

## 2. 业务规则
- 接口路径：`GET /api/hello`
- 无需请求参数（无查询参数、无请求体）
- 返回 JSON 格式数据，包含 `code`、`msg`、`data` 三个字段
- `code` 固定为 `200`，表示接口请求成功
- `msg` 固定为 `"success"`，表示操作成功
- `data` 为欢迎语字符串，内容为 `"Hello Spring Boot"`

## 3. 技术约束
- 使用 Spring Boot 3.x 版本
- 使用 Java 17 进行开发
- 服务端口使用默认 `8080`
- 返回类型使用统一包装类 `ResultVO<String>`
- 代码需符合 Maven 项目标准结构

## 4. 输入输出

### 4.1 输入
- 无请求体
- 无查询参数

### 4.2 输出
- 成功响应示例（HTTP 状态码 200）：
```json
{
  "code": 200,
  "msg": "success",
  "data": "Hello Spring Boot"
}
```

