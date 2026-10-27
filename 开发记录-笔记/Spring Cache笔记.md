## Spring Cache

>用户端展示的菜品套餐都是通过数据库查询得来的，用户端过多，会导致数据库访问压力很大（系统响应会变慢）
>
>和redis的关系是什么样的？
>
>- 用了cache，减少很多模板代码，可以说更方便的去使用redis中的缓存

- 是一个框架，实现了基于注解的缓存功能，springcahce只提供了一层底层，可以切换不同的缓存实现（注解是通用的）

- 
- 

## 使用步骤

导入了cache依赖，再导入spring redis的起步依赖，cache框架会自动使用redis

## 配置

```java
// 注入全局定制后的 ObjectMapper（由 Jackson2ObjectMapperBuilderCustomizer 定制）
    @Resource
    private ObjectMapper objectMapper;
/**
     * RedisCacheManager, 是SpringCache管理redis的类
     * 一开始没有给SpringCache配置序列化反序列化器，导致springcache使用默认的jdk的序列化反序列器处理缓存
     * 导致redis中的value都是二进制的，
     * 如然后配置了统一的jackson的序列化反序列化器，redis中存的数据就是json格式了
     * @param redisConnectionFactory
     * @return
     */
    @Bean
    public RedisCacheManager redisCacheManager(RedisConnectionFactory redisConnectionFactory){
        StringRedisSerializer keySerializer = new StringRedisSerializer();
        // 复用全局 ObjectMapper
        GenericJackson2JsonRedisSerializer valueSerializer = new GenericJackson2JsonRedisSerializer(objectMapper);
        // 2. 全局默认配置（10分钟过期）
        RedisCacheConfiguration defaultCacheConfig = RedisCacheConfiguration.defaultCacheConfig()
                .serializeKeysWith(RedisSerializationContext.SerializationPair.fromSerializer(keySerializer))
                .serializeValuesWith(RedisSerializationContext.SerializationPair.fromSerializer(valueSerializer))
                .entryTtl(Duration.ofHours(12))
                .disableCachingNullValues();
        // 4. 创建缓存管理器：先应用个性化配置，再应用全局配置
        return RedisCacheManager.builder(redisConnectionFactory)
                .cacheDefaults(defaultCacheConfig) // 全局默认配置
                .build();
    }
```



## 常用注解

@EnableCaching，加在启动类上

@Cacheable，方法执行前判断有缓存数据就返回缓存数据，没有就执行方法后，方法的返回值存入缓存

@CachePut，将数据缓存

@CacheEvict，删除一条/多条数据



## cache key的生成：(存到redis中的key是什么样的)

`cacheName::key`  cacheName可以理解为前缀，key使用spEL语法就可以绑定方法的参数从而获得对象的属性id等

```java
@CachePut(cacheNames="userCache", key="#user.id")//key从参数中的user获取
@CachePut(cacheNames="userCache", key="#result.id")//key从返回值中获取, result代表方法的返回值
@CachePut(cacheNames="userCache", key="#p0")//key表示从第一个参数（从0开始）
public User save(@RequestBody User user){
	return user;
}

```



## 关于Cache的序列化和反序列化

问题情景：

1. 最开始并没有任何RedisCacheManager配置，缓存可以正常序列化反序列化；默认key是String的序列化器 value是jdk的序列化器

2. 这里我去验证是不是默认的序列器手动写了一遍默认的序列化器，然后我认为苍穹外卖的SpringCache没有设置过期时间，我想要给缓存设置过期时间，于是了解到`RedisCacheManager`并且做了配置（没有告诉cache框架用什么序列化反序列器，只设置了过期时间），此时用户端再次访问根据分类id查询菜品/套餐时 ==反序列化出现问题== cache框架反序列成Result对象失败，豆包说`RedisCacheManager`的默认序列化器是`JdkSerializationRedisSerializer`(默认使用二进制，只要类实现Serializable接口即可，会保存类型信息).  此时的原因是==类加载冲突==

   ```java
   没有给new JdkSerializationRedisSerializer() 传入 this.getClass().getClassLoader()
   //简单说：你之前的报错，就是 “序列化器用了快递员 A 加载 Result，代码里用了快递员 B 加载 Result，JVM 不认账”；加了 getClassLoader() 后，序列化器和代码用同一个快递员，问题就没了。
   ```

3. 我还尝试对`RedisCacheManager`使用json(jackson)的序列化反序列化器，但是从redis反序列化成Result对象时，还是出了问题。原因是==普通的json序列化不带类型信息==(redis中可读性好具有json结构，但是默认不保存类型信息需要配置开启类型保存)

   ```java
   //如果要使用json格式的序列化反序列化器，需要配置一个带类型的ObjectMapper
   ObjectMapper cacheObjectMapper = objectMapper.copy();//复制一份新的不会影响前端json序列化，前端不需要带类型的json序列化
           cacheObjectMapper.activateDefaultTyping(
                   cacheObjectMapper.getPolymorphicTypeValidator(),
                   ObjectMapper.DefaultTyping.NON_FINAL, // 为非final类保留类型信息
                   JsonTypeInfo.As.PROPERTY // 在JSON中添加 @class 字段记录类型
           );
           //key value的序列化器
           StringRedisSerializer keySerializer = new StringRedisSerializer();
           GenericJackson2JsonRedisSerializer valueSerializer = new GenericJackson2JsonRedisSerializer(cacheObjectMapper);
   ```

4. 但是开启类型保留存在安全漏洞，因此最好还是采用全String的序列化成json的方式，但是这里有一种情况不好处理--你序列化成了json存进去，@Cacheable方法的返回值不是String，springcache会尝试把redis的json字符串反序列化成java对象，如果这个java对象是复杂的含有泛型的会导致报错

   - ```
     SpringCache会识别你方法的返回类型，反序列化时会反序列化成方法的返回类型；
     ```

   - ```
     GenericJackson2JsonRedisSerializer 默认类型保留，默认对LocalDateTime日期序列化反序列化会报错
     其构造器默认使用开启类型保留的objectmapper
     ```

   - ```
     Jackson2JsonRedisSerializer 没有类型保留，默认对LocalDateTime日期序列化反序列化会报错
     ```

5. 总结：
   - 最方便的模式就是使用默认的jdk序列化器（但是要保证classLoader问题）
   - 如果要redis中好看是json格式：就需要GenericJackson2JsonRedisSerializer + 传入objectmapper（开启类型保留 和 注册LocalDateTime序列化器 ）
   - 专门用一个缓存方法返回类型是字符串，调用者手动JSON映射
6. 参考资料
   - [springboot 用redis缓存整合spring cache注解，使用Json序列化和反序列化。 - 枫飘雪落 - 博客园](https://www.cnblogs.com/yanlong300/p/11905978.html) 

## RedisTemplate和SpringCache的配置差异

>https://www.doubao.com/chat/38418182366680578
>
>https://www.doubao.com/my-collection/40926087433879298?type=Thread

首先不管时redistemplate还是springcache，都是在和redis打交道，但是java和redis的数据类型数据结构并不一致。需要通过序列化反序列化完成互相的写入读入操作。

对于这两个redistemplate和springcache默认情况下，不管key/value只要是Object类型的java数据 都是采用二进制的序列化方式（使用`JdkSerializationRedisSerializer`默认序列化器） ; 这就是为什么在redis中看到一堆二进制hex符号; 默认序列化器的优点就是==类型保留(set进去和get出来的都是一个类型))==开箱即用, 缺点就是不方便调试\ (没有可读性)\ 大数据下占用内存大

因此对于想要可读性好,内存占用小, 类型保留方便自动反序列化; 可以选择 `GenericJackson2JsonRedisSerializer`序列化器, 

默认情况下这个序列化器并不会开启类型保留==(只有当序列化的对象是纯 `Object` 类型且泛型擦除时，才会被动加类型)== 比如redisTemplate.opsForValue().set("test", object), set方法的第二个参数接收一个Object类型的参数, 在序列化时当作Object.class处理因此会被动的添加@class字段告诉这个哪一个类, 如果你的RedisTemplate的泛型<String, User>那么就不会添加@class字段；同样的当你去set进去一个键值对时，kv默认使用jdk的原生序列化，从redis中读取（反序列化成java对象时）运行时类型就是你存进去的类型

- RedisTemplate 的 `ValueOperations` 泛型是 `<Object, Object>`，序列化的「目标类型」被解析为 `Object.class`；此时无参构造的 `GenericJackson2JsonRedisSerializer` 会被动添加 `@class` 字段（因为要告诉反序列化端：这个 Object 实际是 XX 类）；

- 而SpringCache序列化时会把具体类型传给序列化器, 所以他就没有触发被动添加@class的逻辑

最核心差异

- **RedisTemplate**：`opsForValue().set(key, value)` 只把 `value` 当作 `Object` 传给序列化器，序列化器只能看到 `Object.class`；
- **SpringCache**：序列化时会把「方法返回类型 + 实际对象类型」传递给序列化器，序列化器明确知道要序列化的是 `User.class`，而非 `Object.class`。

总结一下默认无参的情况下的`GenericJackson2JsonRedisSerializer`, 只有序列化时是Object.class类型才会被动添加@class字段(类型保留), 序列化时具体类型时不会添加@class字段

所以`GenericJackson2JsonRedisSerializer` + 主动开启类型保留, 这样就是最稳妥的情况

### 开启类型保留

GenericJackson2JsonRedisSerializer的构造器中, 传入全局ObjectMapper的副本, 副本中开启类型保留

```java
//如果要使用json格式的序列化反序列化器，需要配置一个带类型的ObjectMapper
ObjectMapper cacheObjectMapper = objectMapper.copy();//复制一份新的不会影响前端json序列化，前端不需要带类型的json序列化
        cacheObjectMapper.activateDefaultTyping(
                cacheObjectMapper.getPolymorphicTypeValidator(),
                ObjectMapper.DefaultTyping.NON_FINAL, // 为非final类保留类型信息
                JsonTypeInfo.As.PROPERTY // 在JSON中添加 @class 字段记录类型
        );
        //key value的序列化器
        StringRedisSerializer keySerializer = new StringRedisSerializer();
        GenericJackson2JsonRedisSerializer valueSerializer = new GenericJackson2JsonRedisSerializer(cacheObjectMapper);
```

这样做的好处是与前端交互时隔离 共享objectMapper处理日期的问题;  前端不需要类型信息, 而redis序列化反序列时需要. 

### 报错判断

使用默认序列化器的特点

- redis中的数据很多二进制符号
- 要序列化的对象必须实现==Serializable接口== 



### 最佳实践配置

1. 创建全局的ObjectMapper，完成对LocalDateTime的注册, 编写多格式日期反序列器

   ```java
   @Configuration
   public class JacksonConfig {
   
       @Bean
       public ObjectMapper objectMapper(){
           ObjectMapper objectMapper = new ObjectMapper();
   
           // 1. 注册Java8时间模块（核心解决LocalDateTime问题）
           JavaTimeModule javaTimeModule = new JavaTimeModule();
           DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
           // 序列化
           javaTimeModule.addSerializer(LocalDateTime.class, new LocalDateTimeSerializer(formatter));
           // 反序列化
           javaTimeModule.addDeserializer(LocalDateTime.class, new LocalDateTimeDeserializer(formatter));
           objectMapper.registerModule(javaTimeModule);
   
           // 2. 通用配置：忽略未知属性，防止反序列化报错
           objectMapper.configure(com.fasterxml.jackson.databind.DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
   
           return objectMapper;
       }
   }
   ```

2. redisTemplateConfig和CacheConfig，使用StringRedisSerializer和Generic+复制一份开启类型保留的objectmapper副本给到Generic序列化器

   ```java
   /**
    * SpringCache的配置类
    */
   @Configuration
   @EnableCaching
   public class CacheConfig {
   
       @Resource
       private ObjectMapper objectMapper;
   
       @Bean
       public RedisCacheManager redisCacheManager(RedisConnectionFactory redisConnectionFactory){
           //序列化器
           ObjectMapper cacheObjectMapper = objectMapper.copy();
           cacheObjectMapper.activateDefaultTyping(
                   cacheObjectMapper.getPolymorphicTypeValidator(),
                   ObjectMapper.DefaultTyping.NON_FINAL,
                   JsonTypeInfo.As.PROPERTY
           );
           StringRedisSerializer stringRedisSerializer = new StringRedisSerializer(StandardCharsets.UTF_8);
           GenericJackson2JsonRedisSerializer jsonRedisSerializer = new GenericJackson2JsonRedisSerializer(cacheObjectMapper);
           //
           return RedisCacheManager.builder(redisConnectionFactory)
                   .cacheDefaults(RedisCacheConfiguration.defaultCacheConfig()
                           .serializeKeysWith(RedisSerializationContext.SerializationPair.fromSerializer(stringRedisSerializer))
                           .serializeValuesWith(RedisSerializationContext.SerializationPair.fromSerializer(jsonRedisSerializer))
                           .entryTtl(Duration.ofHours(12))//过期时间
                           .disableCachingNullValues())
                   .build();
       }
   }
   
   ```

   ```java
   /**
    * redis template的配置类
    */
   @Configuration
   public class RedisConfig {
   
       @Resource
       private ObjectMapper objectMapper;
   
       @Bean("myRedisTemplate")
       @ConditionalOnMissingBean
       public RedisTemplate<String, Object> redisTemplate(RedisConnectionFactory factory) {
           RedisTemplate<String, Object> redisTemplate = new RedisTemplate<>();
           redisTemplate.setConnectionFactory(factory);
           //key / value 序列化器
           ObjectMapper cacheObjectMapper = objectMapper.copy();
           cacheObjectMapper.activateDefaultTyping(//开启类型保留
                   cacheObjectMapper.getPolymorphicTypeValidator(),
                   ObjectMapper.DefaultTyping.NON_FINAL,
                   JsonTypeInfo.As.PROPERTY
           );
           StringRedisSerializer stringRedisSerializer = new StringRedisSerializer(StandardCharsets.UTF_8);
           GenericJackson2JsonRedisSerializer jsonRedisSerializer = new GenericJackson2JsonRedisSerializer(cacheObjectMapper);
   
           redisTemplate.setKeySerializer(stringRedisSerializer);
           redisTemplate.setValueSerializer(jsonRedisSerializer);
           redisTemplate.setHashKeySerializer(stringRedisSerializer);
           redisTemplate.setHashValueSerializer(jsonRedisSerializer);
           redisTemplate.afterPropertiesSet();
   
           return redisTemplate;
       }
   }
   ```

如果使用alibaba的FastJson2代替Jackson，则会更加方便，优点: `默认注册LocalDateTime时间模块`，`适配多种日期格式`, `类型保留依旧要自己开`

然后把HttpMessageConverter换成fastjson2, (返回前端序列化json的过程,这里不需要类型保留)



## 序列化器的选择

|            | GenericJackson2JsonRedisSerializer  开启类型保留 |  JdkSerializationRedisSerializer  默认的序列化器  |
| ---------- | :----------------------------------------------: | :-----------------------------------------------: |
| 内存占用   |                序列化后内存占用小                |                序列化后内存占用大                 |
| 配置复杂度 |  需要手动开启类型保留（不开会导致反序列化报错）  |          开箱即用注意绑定ClassLoader即可          |
| 可读性     |                 redis中方便阅读                  |               redis为二进制不宜调试               |
|            |     最好手动开启类型保留 + 配置日期序列化器      | 要序列化的类必须实现Serialzable接口+序列化UID字段 |



## 进阶：DB事务中的缓存处理

核心正确原则：**缓存操作必须在「事务提交之后」执行！**

安全顺序：

1. 更新DB
2. 事务提交
3. 删除缓存

如果是redisTemplate:  使用 TransactionSynchronization

- ```java
  @Transactional
  public void updateUser(User user) {
      // 1. 先更新数据库（事务内）
      userMapper.updateById(user);
  
      // 2. 事务提交后 再删缓存！！
      TransactionSynchronizationManager.registerSynchronization(
          new TransactionSynchronization() {
              @Override
              public void afterCommit() {
                  // 事务真正提交完成后才执行
                  redisTemplate.delete("user:" + user.getId());
              }
          }
      );
  }
  ```

- ==方案 2：SpringCache 改造（让 @CacheEvict 事务后执行）==

  ```java
  @Transactional
  @CacheEvict(
      value = "user",
      key = "#user.id",
      beforeInvocation = false  // 方法结束后再删！
  )
  public void updateUser(User user) {
      userMapper.updateById(user);
  }
  ```

  @CacheEvict 默认是事务提交后执行！







缓存的思路

```
if(缓存存在) 读取缓存
else 查询数据库并且存入缓存中
when 数据库有变化及时重新载入缓存
```



对苍穹外卖缓存的分析

1. 每个分类的菜品进行缓存
2. 数据库中菜品数据变更时重新缓存



