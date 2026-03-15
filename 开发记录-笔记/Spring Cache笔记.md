## Spring Cache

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

## 序列化和反序列化

问题情景：

1. 最开始并没有任何RedisCacheManager配置，缓存可以正常序列化反序列化

2. 然后我认为苍穹外卖的SpringCache没有设置过期时间，我想要给缓存设置过期时间，于是了解到`RedisCacheManager`并且做了配置（没有告诉cache框架用什么序列化反序列器，只设置了过期时间），此时用户端再次访问根据分类id查询菜品/套餐时 ==反序列化出现问题== cache框架反序列成Result对象失败，豆包说`RedisCacheManager`的默认序列化器是`JdkSerializationRedisSerializer`(默认使用二进制，只要类实现Serializable接口即可，会保存类型信息).  此时的原因是==类加载冲突==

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

## 进阶：序列化器的选择

|            | GenericJackson2JsonRedisSerializer  开启类型保留 | JdkSerializationRedisSerializer  默认的序列化器 |
| ---------- | :----------------------------------------------: | :---------------------------------------------: |
| 内存占用   |                序列化后内存占用小                |               序列化后内存占用大                |
| 配置复杂度 |  需要手动开启类型保留（不开会导致反序列化报错）  |         开箱即用注意绑定ClassLoader即可         |
| 可读性     |                 redis中方便阅读                  |              redis为二进制不宜调试              |







用户端展示的菜品套餐都是通过数据库查询得来的，用户端过多，会导致数据库访问压力很大（系统响应会变慢）



和redis的关系是什么样的？

用了cache，减少很多模板代码，可以说更方便的去使用redis中的缓存



缓存的思路

```
if(缓存存在) 读取缓存
else 查询数据库并且存入缓存中
when 数据库有变化及时重新载入缓存
```



对苍穹外卖缓存的分析

1. 每个分类的菜品进行缓存
2. 数据库中菜品数据变更时重新缓存



