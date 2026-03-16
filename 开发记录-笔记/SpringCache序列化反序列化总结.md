## Spring Cache + Redis + Jackson 序列化反序列化 全维度总结

## 一、核心脉络（整体逻辑串讲）

你在使用 `Spring Cache + Redis` 做缓存时，因**序列化配置不当 + DevTools 类加载器冲突**，触发了一系列反序列化异常（如 `LinkedHashMap` 强转 `Result` 失败、同一类不同加载器强转失败）。

核心逻辑链： `Spring Cache` 抽象层 → 依赖 `Redis` 存储缓存 → 选择 `Jackson` 做 JSON 序列化（替代默认 JDK 二进制序列化）→ JSON 序列化丢失泛型类型 → 叠加 `DevTools` 类加载器冲突 → 触发 `ClassCastException`；注释自定义 `RedisCacheManager` 后，使用默认 JDK 序列化避开问题（但 JDK 序列化不可读）；最终需区分「Redis 内部序列化（需保留类型）」和「前后端 JSON 交互（无需保留类型）」。

 ## 二、关键知识点梳理

### （一）Spring Cache + Redis 核心

1. **Spring Cache 本质**：缓存抽象层，无过期/序列化能力，需通过 `RedisCacheManager`/`RedisCacheConfiguration` 对接 Redis 配置。 

2. **RedisCacheManager 作用**：管理缓存空间规则（序列化器、过期时间、是否缓存 null），自定义配置会覆盖 Spring Boot 自动配置。 

3. **Redis 序列化器分类**：  

   | 序列化器                           | 特点                                                        | 适用场景                                    |
   | ---------------------------------- | ----------------------------------------------------------- | ------------------------------------------- |
   | JdkSerializationRedisSerializer    | 基于 `Serializable`，二进制序列化，类型精准但不可读、体积大 | 开发环境临时调试                            |
   | StringRedisSerializer              | 仅序列化 Key 为字符串，Redis Key 标配                       | 所有场景的 Key 序列化                       |
   | GenericJackson2JsonRedisSerializer | JSON 序列化，可读、跨语言，泛型反序列化易丢失类型           | Redis 内部 Value 序列化（需开启类型保留）   |
   | Jackson2JsonRedisSerializer        | 指定具体类型的 JSON 序列化，精准但灵活性低                  | 缓存固定类型数据（如 `Result<List<Dish>>`） |

4. **Redis 过期时间**：通过 `RedisCacheConfiguration.entryTtl()` 配置，基于**绝对时间戳**（Redis 关机不暂停计时，关机时长消耗剩余过期时间），推荐语义化配置（`Duration.ofHours(12)`），避免手动换算错误（12h=43200 秒≠44000 秒）。 

### （二）Jackson 序列化核心

1. **核心本质**：实现「内存 Java 对象 ↔ JSON 字符串」转换，是前后端交互、Redis JSON 序列化的核心工具。 

2. **核心组件**：   

   - `ObjectMapper`：JSON 转换核心工具，默认不支持 Java8 时间类型；   

   - `Jackson2ObjectMapperBuilderCustomizer`：全局定制 `ObjectMapper`（统一时间格式、注册模块），避免多处重复配置；
   - `SimpleModule`：扩展模块，注册自定义序列化器/反序列化器（如 `LocalDateTime` 多格式解析器）；   - 
   - `JavaTimeModule`：Jackson 扩展模块（需依赖 `jackson-datatype-jsr310`），支持 Java8 时间类型序列化。 

3. **类型保留（activateDefaultTyping）**：   

   - 作用：JSON 序列化时添加类全限定名字段（如 `@class`），解决 Redis 反序列化类型丢失（避免转 `LinkedHashMap`）；  

   - 重载方法差异（Jackson 2.10+ 合规版本）：   

     | 重载方法                                                     | 控制粒度                     | 常用场景                     |
     | ------------------------------------------------------------ | ---------------------------- | ---------------------------- |
     | `activateDefaultTyping(ptv, dt)`                             | 控制「哪些类加类型信息」     | 90% 的 Redis 序列化场景      |
     | `activateDefaultTyping(ptv, dt, includeAs)`                  | 新增控制「类型信息嵌入方式」 | 避免 `@class` 字段冲突       |
     | `activateDefaultTyping(ptv, dt, includeAs, typePropertyName)` | 新增控制「类型字段名」       | 自定义类型字段（如 `_type`） |


- 适用场景：仅 Redis 内部序列化，**前后端交互绝对禁用**（类型信息对前端无意义）。 

### （三）类加载器核心 

1. **DevTools RestartClassLoader**：Spring Boot DevTools 为热重启创建的专属类加载器，会导致同一类（如 `Result`）被「app 类加载器 + RestartClassLoader」双重加载。 

2. **JVM 类唯一性规则**：类全限定名 + 类加载器 共同决定类的唯一性，不同加载器加载的同一类视为不同类，强转触发 `ClassCastException`。 

## 三、常见坑及避坑方案

| 坑点                              | 表现                                 | 避坑方案                                                     |
| --------------------------------- | ------------------------------------ | ------------------------------------------------------------ |
| Redis 与 Jackson 序列化规则不一致 | 缓存数据互通失败（JSON ↔ 二进制）    | 统一 `RedisTemplate` 和 `RedisCacheManager` 的序列化器       |
| JSON 序列化丢失泛型类型           | 反序列化 `Result` 转 `LinkedHashMap` | 1. Redis 序列化开启 `activateDefaultTyping`；2. 缓存业务数据（如 `List<Dish>`）而非 `Result` |
| DevTools 类加载器冲突             | `Result` 强转 `Result` 失败          | 1. 开发环境禁用 DevTools；2. 序列化配置指定统一类加载器；3. 生产移除 DevTools |
| Java8 时间类型序列化失败          | `InvalidDefinitionException`         | 注册 `JavaTimeModule`，全局统一时间格式（如 `yyyy-MM-dd HH:mm:ss`） |
| @CacheEvict 仅写 cacheNames       | `NoSuchCacheException`               | 批量清空加 `allEntries=true`，精准删除加 `key` 属性          |
| 前后端 JSON 交互添加类型信息      | 前端拿到冗余 `@class` 字段           | 前后端交互禁用 `activateDefaultTyping`                       |
| 缓存 null 值                      | `Cannot serialize null` 异常         | `RedisCacheConfiguration.disableCachingNullValues()`         |

## 四、典型报错原因及解决方案 

### 报错 1：ClassCastException（LinkedHashMap → Result）

- **原因**：JSON 反序列化丢失类型（默认转 `LinkedHashMap`）+ DevTools 类加载器冲突；

- **解决方案**：  

  1. 短期：注释自定义 `RedisCacheManager`，使用默认 JDK 序列化；  

  2. 长期：Redis 序列化开启 `activateDefaultTyping` 保留类型 + 统一类加载器；  

  3. 最优：缓存业务数据（如 `List<Dish>`），不缓存 `Result` 包装类。 

### 报错 2：ClassCastException（Result → Result，不同加载器） 

- **原因**：DevTools 的 `RestartClassLoader` 导致类重复加载； 

- **解决方案**：禁用 DevTools / 序列化配置中 `objectMapper.setClassLoader(Thread.currentThread().getContextClassLoader())` / 生产移除 DevTools。 

### 报错 3：InvalidDefinitionException（LocalDateTime 不支持） 

- **原因**：Jackson 未注册 `JavaTimeModule`；
- **解决方案**：添加 `jackson-datatype-jsr310` 依赖 + 注册 `JavaTimeModule`。 

### 报错 4：NoSuchCacheException（@CacheEvict 仅写 cacheNames） 

- **原因**：`@CacheEvict` 默认删除指定 Key，未指定 `key` 且未开 `allEntries=true`； 
- **解决方案**：批量清空加 `allEntries=true`，精准删除加 `key` 属性（如 `key = "'category:' + #categoryId + ':dish'"`）。 

## 五、最佳实践总结 

1. **序列化配置**：   

   - Redis 内部：用 `GenericJackson2JsonRedisSerializer`（开启 `activateDefaultTyping`），统一 `RedisTemplate` 和 `RedisCacheManager` 配置；   

   - 前后端交互：用 `Jackson` 序列化（禁用类型保留），全局统一时间格式，不传递类型信息。 

2. **缓存设计**：仅缓存业务数据（List/实体类），不缓存接口包装类（`Result`），简化序列化且数据更通用。 

3. **环境隔离**：开发环境可临时用 JDK 序列化调试，生产用 JSON 序列化（开启类型保留）+ 移除 DevTools。 
4. **配置原则**：语义化配置（如 `Duration.ofHours(12)`），全局定制 `ObjectMapper`，避免重复配置。