# 员工宿舍管理系统

基于 Spring Boot、JPA 和 H2 的全栈学习项目。支持添加员工、添加宿舍、办理入住和退宿，入住时检查容量与重复入住。

## 启动

需要 JDK 21 和 Maven。

```powershell
mvn spring-boot:run
```

浏览器打开 http://localhost:8080 。数据保存在项目的 data 目录。

## 接口

- GET / POST /api/employees
- GET / POST /api/dorms
- GET / POST /api/stays
- DELETE /api/stays/{id}

这是本地学习用的初始版本，尚未实现员工和宿舍编辑、删除及历史入住记录。
