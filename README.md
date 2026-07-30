# hea-common — 共享库

[hea](../hea) 与 [hea-server-backend](../hea-server-backend) 共用的领域模型与同步 DTO 库。发布到 Maven 中央仓库（`io.github.guwan:hea-common`）。

## 引入方式

### Gradle

```groovy
implementation 'io.github.guwan:hea-common:0.1.0'
```

### Maven

```xml
<dependency>
  <groupId>io.github.guwan</groupId>
  <artifactId>hea-common</artifactId>
  <version>0.1.0</version>
</dependency>
```

## 内容

### domain（JPA 实体）

| 类 | 说明 |
| --- | --- |
| `Patient` `PatientReg` `PatientAdvice` `PatientDrug` `PatientDispensing` | 患者及其挂号/医嘱/用药/发药 |
| `Staff` `User` | 员工与用户 |
| `Drug` `Advice` `Dispensing` `Notice` `Blog` | 药品、医嘱建议、发药、公告、博客 |

### sync（同步 DTO）

`DrugSync`、`PatientSync`、`StaffSync`：客户端与中转服务器之间数据同步用的数据载体。

### vo（视图对象）

`PatientVo`、`PatientRegVo`、`PatientAdviceVo`、`PatientDrugVo`、`DispensingVo`：前端展示与接口传输用。

## 依赖

仅 `compileOnly` 依赖 `jakarta.persistence-api`、`agicSupport`、`lombok`，由使用方提供实现，保持库轻量。

## 构建

```bat
gradlew.bat build
gradlew.bat publishToMavenLocal     :: 本地发布
gradlew.bat publish                 :: 发布到 Sonatype 中央仓库（需 gradle.properties 配置签名/账号）
```

> `gradle.properties` 中的 `ossrhUsername` / `ossrhPassword` / GPG 签名信息为本地敏感配置，不入仓库。
