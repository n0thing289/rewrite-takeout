package com.sky.config;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.Resource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.cache.RedisCacheConfiguration;
import org.springframework.data.redis.cache.RedisCacheManager;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.serializer.GenericJackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.JdkSerializationRedisSerializer;
import org.springframework.data.redis.serializer.RedisSerializationContext;
import org.springframework.data.redis.serializer.StringRedisSerializer;

import java.time.Duration;

@Configuration
public class CacheConfig {
    @Resource
    private ObjectMapper objectMapper;

    /**
     * 这里是采用带java类型的json序列化方式
     *
     * RedisCacheManager, 是SpringCache管理redis的类
     * 一开始没有给SpringCache配置序列化反序列化器，导致springcache使用默认的jdk的序列化反序列器处理缓存
     * 导致redis中的value都是二进制的，
     * 如然后配置了统一的jackson的序列化反序列化器，redis中存的数据就是json格式了
     * @param redisConnectionFactory
     * @return
     */
    @Bean
    public RedisCacheManager redisCacheManager(RedisConnectionFactory redisConnectionFactory){
        /**
         * 这里是采用带java类型的json序列化方式
         */
        // 关键1：给 GenericJackson2JsonRedisSerializer 开启「类型保留」
        // 让 JSON 序列化时记录类的全限定名，反序列化时能精准还原类型
        // 复用全局 ObjectMapper
        ObjectMapper cacheObjectMapper = objectMapper.copy();//复制一份新的不会影响前端json序列化，前端不需要带类型的json序列化
        cacheObjectMapper.activateDefaultTyping(
                cacheObjectMapper.getPolymorphicTypeValidator(),
                ObjectMapper.DefaultTyping.NON_FINAL, // 为非final类保留类型信息
                JsonTypeInfo.As.PROPERTY // 在JSON中添加 @class 字段记录类型
        );
        //key value的序列化器
        StringRedisSerializer keySerializer = new StringRedisSerializer();
        GenericJackson2JsonRedisSerializer valueSerializer = new GenericJackson2JsonRedisSerializer(cacheObjectMapper);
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

    /**
     * 默认的RedisCacheManager的基础上增加全局过期时间
     * @param redisConnectionFactory
     * @return
     */
//    @Bean("redisCacheManager")
    public RedisCacheManager redisCacheManager2(RedisConnectionFactory redisConnectionFactory){
        StringRedisSerializer keySerializer = new StringRedisSerializer();
        JdkSerializationRedisSerializer valueSerializer = new JdkSerializationRedisSerializer(this.getClass().getClassLoader());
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
}
