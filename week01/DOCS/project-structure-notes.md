```
# 项目结构说明
## 1. 启动类信息
- 包名：com.example.springboothello
- 类名：SpringbootHelloApplication

## 2. resources 目录作用
- application.properties：Spring Boot 核心配置文件，可配置端口、数据库连接、日志级别等；
- static：存放静态资源（HTML、CSS、JavaScript、图片等），可直接通过浏览器访问；
- templates：存放模板引擎文件（如 Thymeleaf、Freemarker），需通过 Controller 渲染后访问。

## 3. 项目结构理解
- Spring Boot 项目遵循 “约定大于配置” 原则，启动类必须放在主包根目录，才能扫描到子包的 Controller/Service 等组件；
- pom.xml 是 Maven 核心文件，通过引入 `spring-boot-starter-web` 依赖，无需手动配置 Tomcat 和 Spring MVC，实现 “开箱即用”；
- 资源目录和代码目录分离，便于管理配置文件和业务代码，符合 Java 项目的规范。
```

