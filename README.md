# xugu-dialect
虚谷数据库 Hibernate 方言包

基于 Hibernate ORM 7.4.0.Final 适配。

## 版本信息

- Hibernate ORM: 7.4.0.Final
- Java: 17+

## 使用方式

在 `pom.xml` 中添加依赖：

```xml
<dependency>
    <groupId>com.xugudb</groupId>
    <artifactId>xugu-dialect</artifactId>
    <version>7.4.0</version>
</dependency>
```

在 Hibernate 配置中指定方言：

```properties
hibernate.dialect=com.xugu.dialect.XuguDialect
```
