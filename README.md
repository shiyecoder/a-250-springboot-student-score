# 基于SpringBoot的学生成绩管理系统的设计与实现

**项目编号** `A-250`  
**技术栈** SpringBoot

需要源码、SQL 或配套资料，请通过[领取说明](https://github.com/shiyecoder/project-showcase/blob/main/GET-PROJECT.md)里的微信或抖音联系，发送「领取项目 A-250，基于SpringBoot的学生成绩管理系统的设计与实现」。具体材料以回复为准。

### 项目简介
本系统以 **Spring Boot 1.5.2.RELEASE + MyBatis 1.2.0 + MySQL 8.0.33** 为技术栈，目标是构建一套“角色清晰、流程完整、数据可查”的学生成绩管理系统，具体目标包括：
- 为管理员提供成绩、学生、班级、用户、公共等后台管理能力，保证基础数据可维护、业务记录可追溯；
- 为学生提供成绩、学生、班级、用户、公共等前台功能，覆盖从进入到办结的完整链路；
- 以 4 张数据表承载业务实体，保证t_score、t_class、t_student、t_user之间的关联关系在数据库层面有明确约束；
- 对外提供 35 个接口，前后端通过统一的响应结构（code / message / data）交互，降低联调成本；
- 功能范围覆盖：学生档案管理、班级信息管理、成绩录入与编辑、Excel 批量导入、成绩详情查看、班级成绩排名；
- 在部署上只依赖 JDK 运行环境与 MySQL，不引入 Redis、消息队列等中间件，保证在单机上可完整运行。

### 功能要点

- 学生档案管理、班级信息管理、成绩录入与编辑、Excel 批量导入、成绩详情查看、班级成绩排名

[返回项目总目录](https://github.com/shiyecoder/project-showcase)
