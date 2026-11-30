## Spring Boot 4.1.1 webapi应用 快速开发框架

封装常用CRUD，单表、一对多、树型表，实现业务功能的快速开发

## 前端效果

<img src="./src/main/resources/static/demo/用户管理-1.png" width="1920" height="920" alt="用户管理-1.png">
<img src="./src/main/resources/static/demo/用户管理-2.png" width="1920" height="920" alt="用户管理-2.png">
<img src="./src/main/resources/static/demo/角色管理-1.png" width="1920" height="920" alt="角色管理-1.png">
<img src="./src/main/resources/static/demo/角色管理-2.png" width="1920" height="920" alt="角色管理-2.png">
<img src="./src/main/resources/static/demo/部门管理.png" width="1920" height="920" alt="部门管理.png">
<img src="./src/main/resources/static/demo/字典管理.png" width="1920" height="920" alt="字典管理.png">
<img src="./src/main/resources/static/demo/综合示例-1.png" width="1920" height="920" alt="综合示例-1.png">
<img src="./src/main/resources/static/demo/综合示例-2.png" width="1920" height="920" alt="综合示例-2.png">
<img src="./src/main/resources/static/demo/综合示例-3.png" width="1920" height="920" alt="综合示例-3.png">


## 使用到的组件包

| 组件名称 | 说明 |
| --- | --- |
| knife4j |  Api文档 |
| mysql |  mysql驱动 |
| mybatis-plus |  ORM |
| mybatis-plus分页  | 定义MyPageQueryMapper，impl快速实现分也功能 |
| freemarker | 代码生成 |
| redis  | 缓存 |
| sa-token  | 权限认证 |
| hutool  | 通用工具包 |
| mqtt | 接收/发送MQTT消息 |
| fesod | excel导入导出，搭配gotenberg转成pdf |

## 项目目录

``` text
MySpringBoot/
    ├── src/
    │   ├── main/
    │   │   ├── java/
    │   │   │   └── com/
    │   │   │       └── xxx/
    │   │   │           └── myspringboot/
    │   │   │               ├── dto/
    │   │   │               │   ├── event/  ApplicationEvent事件发布载体
    │   │   │               │   ├── input/  Post实体对象
    │   │   │               │   ├── output/ 接口返回的实体对象
    │   │   │               ├── util/ 工具类
    │   │   │               ├── common/ 通用方法、常量
    │   │   │               ├── config/  各个扩展的统一配置信息
    │   │   │               ├── entity/
    │   │   │               │   ├── log/ 日至实体
    │   │   │               │   ├── sys/ 系统模块
    │   │   │               │   ├── base/ 实体基类
    │   │   │               │   ├── enums/ 枚举
    │   │   │               │   ├── Tree.java 演示-树类型
    │   │   │               │   ├── Contract.java 演示-主表
    │   │   │               │   └── ContractItem.java 演示-明细表
    │   │   │               ├── mapper/ mapper
    │   │   │               │   ├── common/
    │   │   │               │   │   └── MyPageQueryMapper.java 自定义分页mapper
    │   │   │               ├── handler/ 全剧异常处理、db数据变化审计、Mybatis-Plus自动填充等
    │   │   │               ├── service/ 接口
    │   │   │               │   ├── impl/ 接口实现
    │   │   │               ├── listener/ event消息监听处理
    │   │   │               ├── annotation/  自定义权限注解
    │   │   │               ├── controller/ 接口控制器
    │   │   │               ├── properties/ 配置文件实体对象
    │   │   │               └── MySpringBootApplication.java
    │   │   └── resources/
    │   │       ├── static/
    │   │       ├── templates/ 自定义代码生成模版
    │   │       ├── application.yml  配置文件入口选择
    │   │       ├── logback-spring.xml log配置文件
    │   │       ├── application-dev.yml 开发环境
    │   │       └── application-prod.yml 生产环境

    ├── logs/ 日志目录
    ├── pom.xml
    ├── volumes/ docker使用-v，方便本地测试
    │   ├── logs/
    │   ├── wwwroot/
    │   ├── logback-spring.xml
    │   └── application-prod.yml
    ├── wwwroot/
    │   ├── uploads/
    │   └── sqlscript/ sql视图、存储过程等脚步
    ├── Dockerfile
```

## 生产环境下由Nginx托管静态文件
```
server {
listen 80;
server_name domain.com;

    # 静态文件直接由 Nginx 返回
    location /uploads/ {
        alias /data/myapp/wwwroot/uploads/;
        expires 30d;
        add_header Cache-Control "public";
    }

    # 其他请求转发给 Spring Boot
    location / {
        proxy_pass http://127.0.0.1:8080;
        proxy_set_header Host $host;
        proxy_set_header X-Real-IP $remote_addr;
    }
}
```