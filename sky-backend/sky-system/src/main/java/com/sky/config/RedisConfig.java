package com.sky.config;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.GenericJackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.StringRedisSerializer;

/**
 * 比原版的redis配置更精简，使用官方封装的类
 */
@Configuration
@Slf4j
public class RedisConfig {

    // 注入全局定制后的 ObjectMapper（由 Jackson2ObjectMapperBuilderCustomizer 定制）
    @Resource
    private ObjectMapper objectMapper;

    /**
     * 你提供的这份RedisTemplate配置整体**非常规范、符合Spring Boot+Redis的最佳实践**，我先拆解其核心设计、优点，再指出需要注意的细节和可优化的点。
     *
     * ### 一、配置核心总结
     * 你定义了一个命名为`myRedisTemplate`的RedisTemplate Bean，核心规则：
     * - Key（普通Key/Hash Key）：使用`StringRedisSerializer`（字符串序列化）；
     * - Value（普通Value/Hash Value）：使用`GenericJackson2JsonRedisSerializer`（带类型信息的JSON序列化）；
     * - 加了`@ConditionalOnMissingBean`避免Bean冲突，调用`afterPropertiesSet`确保配置生效。
     *
     * ### 二、这份配置的核心优点（值得肯定）
     * 1. **序列化器选择极其合理**
     *    - Key用`StringRedisSerializer`：符合Redis的key最佳实践（Redis的key推荐用字符串，避免Jdk序列化导致的二进制乱码，比如默认序列化后的key是`\xac\xed\x00\x05t\x00\x0etest:integer`，而String序列化后是清晰的`test:integer`）；
     *    - Value用`GenericJackson2JsonRedisSerializer`：相比普通的`Jackson2JsonRedisSerializer`，它会**保存Java类型信息**（如`{"@class":"java.lang.Integer","value":123}`），反序列化时能精准转回原类型（比如Integer不会变成Long/LinkedHashMap），这正好解决了你之前关心的“Integer取出类型”问题；
     *    - 覆盖Hash序列化：很多开发者只配置普通Key/Value，忽略Hash结构，你同时配置了`hashKeySerializer`和`hashValueSerializer`，避免Hash类型数据序列化异常。
     *
     * 2. **避免Bean冲突，符合自动配置规范**
     *    - `@ConditionalOnMissingBean`：确保只有当容器中没有`RedisTemplate<String, Object>`类型的Bean时，才创建这个自定义Bean，避免和默认RedisTemplate、其他自定义RedisTemplate冲突；
     *    - 显式命名Bean（`name = "myRedisTemplate"`）：方便后续精准注入，不会和Spring默认的匿名RedisTemplate混淆。
     *
     * 3. **细节处理到位**
     *    - 调用`redisTemplate.afterPropertiesSet()`：这是RedisTemplate官方建议的初始化方法，会校验序列化器配置、初始化连接池等，避免“配置了序列化器但未生效”的隐性问题。
     *
     * ### 三、需要注意的关键细节（避坑点）
     * 1. **GenericJackson2JsonRedisSerializer的类型信息问题**
     *    它的核心优势是保存类型信息，但也有两个小问题：
     *    - 存储体积增加：JSON中会多出`@class`字段（比如存Integer 123，实际存储的是`{"@class":"java.lang.Integer","value":123}`），比纯字符串`"123"`占用更多Redis内存；
     *    - 跨语言兼容性：如果有Java以外的服务（如Python/Go）读取这个Redis值，需要处理`@class`字段，否则解析会出错。
     *    ✅ 解决方案：如果不需要跨语言，这个问题可忽略；如果需要跨语言，可改用`Jackson2JsonRedisSerializer`（需手动指定泛型反序列化）。
     *
     * 2. **注入时必须指定Bean名称**
     *    因为你给Bean命名为`myRedisTemplate`，注入时不能直接用`@Autowired RedisTemplate<String, Object> redisTemplate`（会注入Spring默认的RedisTemplate），必须显式指定名称：
     *    ```java
     *    // 方式1：@Resource指定name（推荐）
     *    @Resource(name = "myRedisTemplate")
     *    private RedisTemplate<String, Object> myRedisTemplate;
     *
     *    // 方式2：@Autowired + @Qualifier
     *    @Autowired
     *    @Qualifier("myRedisTemplate")
     *    private RedisTemplate<String, Object> myRedisTemplate;
     *    ```
     *
     * 3. **@ConditionalOnMissingBean的生效范围**
     *    这个注解默认匹配**同类型**的Bean（`RedisTemplate<String, Object>`），如果你的项目中还有其他自定义的`RedisTemplate<String, Object>`（哪怕名称不同），这个注解会失效，导致无法创建`myRedisTemplate`。
     *    ✅ 解决方案：如果需要严格控制，可指定注解的`type`属性：
     *    ```java
     *    @ConditionalOnMissingBean(type = "org.springframework.data.redis.core.RedisTemplate")
     *    ```
     *
     * 4. **Integer反序列化的结果（针对你之前的问题）**
     *    在这份配置下，你插入`Integer`类型的value，取出时**必然是Integer类型**（因为`GenericJackson2JsonRedisSerializer`保存了`@class:"java.lang.Integer"`的类型信息），无需手动类型转换，这是和其他序列化器的核心区别。
     *
     * ### 四、可优化的点（让配置更健壮）
     * 针对`GenericJackson2JsonRedisSerializer`的默认行为，可自定义`ObjectMapper`解决日期序列化、空值处理等问题，优化后的配置如下：
     * ```java
     * import com.fasterxml.jackson.annotation.JsonInclude;
     * import com.fasterxml.jackson.databind.ObjectMapper;
     * import com.fasterxml.jackson.databind.jsontype.impl.LaissezFaireSubTypeValidator;
     * import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
     * import lombok.extern.slf4j.Slf4j;
     * import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
     * import org.springframework.context.annotation.Bean;
     * import org.springframework.context.annotation.Configuration;
     * import org.springframework.data.redis.connection.RedisConnectionFactory;
     * import org.springframework.data.redis.core.RedisTemplate;
     * import org.springframework.data.redis.serializer.GenericJackson2JsonRedisSerializer;
     * import org.springframework.data.redis.serializer.StringRedisSerializer;
     *
     * @Slf4j
     * @Configuration
     * public class RedisConfig {
     *
     *     @Bean(name = "myRedisTemplate")
     *     @ConditionalOnMissingBean
     *     public RedisTemplate<String, Object> redisTemplate(RedisConnectionFactory factory) {
     *         log.info("RedisTemplate模板创建中");
     *         RedisTemplate<String, Object> redisTemplate = new RedisTemplate<>();
     *         redisTemplate.setConnectionFactory(factory);
     *
     *         // 1. 自定义ObjectMapper，解决日期、空值、类型校验问题
     *         ObjectMapper objectMapper = new ObjectMapper();
     *         // 忽略空值字段，减少存储体积
     *         objectMapper.setSerializationInclusion(JsonInclude.Include.NON_NULL);
     *         // 支持JDK8日期类型（LocalDateTime/LocalDate等）
     *         objectMapper.registerModule(new JavaTimeModule());
     *         // 类型校验：允许所有类型（避免反序列化类型异常）
     *         objectMapper.activateDefaultTyping(LaissezFaireSubTypeValidator.instance,
     *                 ObjectMapper.DefaultTyping.NON_FINAL);
     *
     *         // 2. 序列化器定义（复用ObjectMapper，避免重复创建）
     *         StringRedisSerializer stringRedisSerializer = new StringRedisSerializer();
     *         GenericJackson2JsonRedisSerializer jsonRedisSerializer = new GenericJackson2JsonRedisSerializer(objectMapper);
     *
     *         // 3. 配置序列化器（普通Key/Value + Hash Key/Value）
     *         redisTemplate.setKeySerializer(stringRedisSerializer);
     *         redisTemplate.setValueSerializer(jsonRedisSerializer);
     *         redisTemplate.setHashKeySerializer(stringRedisSerializer);
     *         redisTemplate.setHashValueSerializer(jsonRedisSerializer);
     *
     *         // 4. 初始化生效
     *         redisTemplate.afterPropertiesSet();
     *         return redisTemplate;
     *     }
     * }
     * ```
     * **优化点说明**：
     * - 自定义`ObjectMapper`：支持LocalDateTime等JDK8日期类型（默认序列化会出错），忽略空值字段减少内存占用；
     * - 复用`ObjectMapper`：避免每次序列化都创建新的ObjectMapper，提升性能；
     * - 显式配置类型校验：避免反序列化时的类型安全异常。
     *
     * ### 总结
     * 1. **核心结论**：你的原始配置规范、无明显错误，是生产环境可用的RedisTemplate配置；
     * 2. **关键优势**：序列化器选择合理、覆盖Hash结构、避免Bean冲突、细节处理到位；
     * 3. **注意事项**：注入时需指定Bean名称、`GenericJackson2JsonRedisSerializer`会增加存储体积（需根据跨语言需求选择）；
     * 4. **优化方向**：自定义`ObjectMapper`解决日期序列化、空值处理等场景问题。
     *
     * 这份配置完全能解决你之前关心的“Integer存入取出类型一致”的问题，且在生产环境中具备足够的健壮性。
     * @param factory
     * @return
     */
    @Bean(name = "myRedisTemplate")
    @ConditionalOnMissingBean
    public RedisTemplate<String, Object> redisTemplate(RedisConnectionFactory factory){
        log.info("RedisTemplate模板创建中");
        RedisTemplate<String, Object> redisTemplate = new RedisTemplate<>();
        // 关键：复制全局 ObjectMapper，避免影响前后端 JSON 序列化
        ObjectMapper redisObjectMapper = objectMapper.copy();
        // 给 RedisTemplate 的 ObjectMapper 开启类型保留
        redisObjectMapper.activateDefaultTyping(
                redisObjectMapper.getPolymorphicTypeValidator(),
                ObjectMapper.DefaultTyping.NON_FINAL, // 非final类保留类型（覆盖你的业务类）
                JsonTypeInfo.As.PROPERTY // 类型信息作为 JSON 属性（@class 字段）
        );
        StringRedisSerializer stringRedisSerializer = new StringRedisSerializer();
        GenericJackson2JsonRedisSerializer genericJackson2JsonRedisSerializer = new GenericJackson2JsonRedisSerializer(redisObjectMapper);// 复用全局定制的 ObjectMapper（无需重复配置时间序列化）
        // 定义序列化器
        redisTemplate.setConnectionFactory(factory);
        // 配置普通 Key/Value 序列化
        redisTemplate.setKeySerializer(stringRedisSerializer);
        redisTemplate.setValueSerializer(genericJackson2JsonRedisSerializer);
        //hash
        redisTemplate.setHashKeySerializer(stringRedisSerializer);
        redisTemplate.setHashValueSerializer(genericJackson2JsonRedisSerializer);
        // 可选：调用 afterPropertiesSet 确保配置生效（RedisTemplate 官方建议）
        redisTemplate.afterPropertiesSet();
        return redisTemplate;
    }
}
