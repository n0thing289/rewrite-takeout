## 技术点

- springboot（Spring+SpringMvc+Mybatis）、Mybatisplus、Redis
- 
- spring系列的，直接导入spring-boot-starter-parent 这个夫项目（依赖和插件版本都写好了继承就可以）
- `mybatisplus` `mybatisplus-test` `java-jwt` `knife4j` `hutool`
- mvc+数据库
- 热部署
- jwt



## 遇到的新api

- springboot
  - 的ObjectUtils  isEmpty()挺好用的拿来判断字符串有没有内容
  - 的DigestUtil
  - BeanUtils.copyProperties （貌似record的也可以复制到class的bean对象）
  - 
- apache 的common包
  - StringUtils.join(dateList, ",");  将list转换为字符串，中间用分隔符分隔开

- java stream

  - 组装数据时的几个新用法

    - ```java
      Map<Long, Orders> ordersMap = ordersList.stream().collect(Collectors.toMap(Orders::getId, orders -> orders));
      ```

    - ```java
      Map<Long, List<OrderDetail>> orderDetailListByGrouping = orderDetailList.stream().collect(Collectors.groupingBy(OrderDetail::getOrderId));
      ```

    - ```java
      Collections.emptyList()
      CollectionUtils.isEmpty(ordersList)
      ```


- Duration

  - Duration.ofHours(12) 表示现在的时间加上12小时的时间，结合duration对象.toMillis()可以很方便得到12小时后的毫秒

    等价于`System.currentMillis() + 12h的毫秒` 



MVC配置， 一般用WebMvcConfigurer

>[WebMvcConfigurer和WebMvcConfigurationSupport（MVC配置）-CSDN博客](https://blog.csdn.net/o0way0o/article/details/135320565)

## 登陆的流程

1. 前端发起登陆请求，内有账号密码
2. 后端接收账号密码，查询数据库
   1. 检验有没有用户
   2. 检验密码对不对
   3. 检验状态是否可用
3. 后端生成token，并返回给前端

## 登陆后访问后端

1. 前端每次请求都要携带token
2. 后端拦截器拦截请求，检查token
   1. 校验token的签名
   2. 校验是否过期
   3. 把token存入ThreadLocal中
3. 后端控制器执行完毕后，用afterCompletion拦截器方法，清理ThreadLocal



刷新token

## 关于JWT的负载

负载部分是一个json，具有数据类型，用java-jwt去解码的时候，claims会转换类型。数字小转成Integer 超过Integer范围用Long接收, `意味着我担心的Long变Integer精度变小是多虑了`

```java
Long maxValue = 2147483647 + 1L;//假如这里没有+1 虽然声明了Long，但是getClaims的时候是Integer类型，于是我去测试在Integer最大值加1会不会出错，实际上这个库的开发者想到了这一点，解析负载的数字类型时，超过Integer范围会用Long去接收
//Integer.MAX_VALUE=2147483647
//Long.MAX_VALUE=9223372036854775807
String token = JWTUtil.generate(Map.of(JWTProperties.EMP_ID, maxValue));
Map<String, Object> claims = JWTUtil.getClaimsByVerified(token);
System.out.println(claims.get(JWTProperties.EMP_ID).getClass());//打印出来的时Long型 
```



## 日期处理

>1 前端后端交互之间的日期
>
>2 后端数据库交互之间的日期

### 前端后端交互之间的日期(jackson)

默认情况下，Jackson 会将 `java.util.Date` 序列化为时间戳（毫秒数）

`StdDateFormat` 是 Jackson 2.9+ 的 ISO-8601(`1970-01-01T02:30:00.000+00:00`) 实现



jackson配置

```java
@Configuration
public class JacksonConfig {

    @Bean
    public Jackson2ObjectMapperBuilderCustomizer jackson2ObjectMapperBuilderCustomizer(){
        return builder -> {
            // 1. 创建自定义模块，注册LocalDateTime的多格式反序列化器
            SimpleModule module = new SimpleModule();
            module.addDeserializer(LocalDateTime.class, new MultiFormatLocalDateTimeDeserializer());

            module.addSerializer(LocalDateTime.class, new LocalDateTimeSerializer(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            // （可选）如果需要适配LocalDate/LocalTime，可补充对应的多格式反序列化器
            // module.addDeserializer(LocalDate.class, new MultiFormatLocalDateDeserializer());
            // module.addDeserializer(LocalTime.class, new MultiFormatLocalTimeDeserializer());

            // 2. 注册模块到Jackson
            builder.modules(module);

            // 3. 可选：配置序列化格式（接口返回时的统一格式）// 3. 注释掉的simpleDateFormat：只对java.util.Date生效，对LocalDateTime无用
//            builder.simpleDateFormat("yyyy-MM-dd HH:mm:ss");
        };
    }
}

```

MultiFormatLocalDateTimeDeserializer.class

```java
/**
 * 自定义的多格式LocalDateTime反序列化器
 */
public class MultiFormatLocalDateTimeDeserializer extends StdDeserializer<LocalDateTime> {

    // 定义需要兼容的所有日期时间格式（按优先级排序，先匹配的先解析）
    private static final List<DateTimeFormatter> FORMATTERS = Arrays.asList(
            // 1. ISO 8601标准格式（优先解析，比如2026-03-07T15:30:00、2026-03-07T15:30:00+08:00）
            DateTimeFormatter.ISO_LOCAL_DATE_TIME,
            DateTimeFormatter.ISO_OFFSET_DATE_TIME,
            // 2. 自定义格式1：带前导零（yyyy-MM-dd HH:mm:ss），比如2026-03-07 15:30:00
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"),
            // 3. 自定义格式2：不带前导零（yyyy-M-d H:m:s），比如2026-3-7 15:3:0
            DateTimeFormatter.ofPattern("yyyy-M-d H:m:s"),
            // 4. 仅日期格式（自动补00:00:00），比如2026-03-07 → 2026-03-07 00:00:00
            DateTimeFormatter.ofPattern("yyyy-MM-dd"),
            DateTimeFormatter.ofPattern("yyyy-M-d")
    );
    // 时区固定为东八区（GMT+8）
    private static final ZoneId DEFAULT_ZONE = ZoneId.of("GMT+8");

    public MultiFormatLocalDateTimeDeserializer(){
        super(LocalDateTime.class);
    }

    @Override
    public LocalDateTime deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException, JacksonException {
        String value = jsonParser.getText().trim(); // 去除首尾空格，避免格式干扰

        // 场景1：尝试解析为时间戳（毫秒/秒级数字字符串）
        try {
            long timestamp = Long.parseLong(value);
            // 区分秒级（10位）和毫秒级（13位）时间戳
            if (value.length() == 10) {
                timestamp *= 1000; // 秒转毫秒
            }
            return LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), DEFAULT_ZONE);
        } catch (NumberFormatException e) {
            // 不是时间戳，继续尝试日期字符串格式
        }

        // 场景2：依次尝试解析多种日期字符串格式
        for (DateTimeFormatter formatter : FORMATTERS) {
            try {
                // 先尝试直接解析
                return LocalDateTime.parse(value, formatter);
            } catch (DateTimeParseException e) {
                // 该格式解析失败，尝试下一个
                continue;
            }
        }

        // 所有格式都解析失败，抛出异常（会被全局异常处理器捕获）
        throw new DateTimeParseException(
                "无法解析日期时间格式：" + value + "，支持的格式包括：ISO 8601、yyyy-MM-dd HH:mm:ss、yyyy-M-d H:m:s、时间戳",
                value, 0
        );
    }
}

```





### 后端数据库交互之间的日期

[MySQL 时间类型与 Java 日期时间类对应关系详解_mysql datetime类型对应java类型-CSDN博客](https://blog.csdn.net/qq_44805265/article/details/148423270)

java和数据库交互使用 LocalDateTime 和 datetime 交互

前者你需要学习记住LocalDateTime类有关的方法，后者只需要记住数据库使用datetime这种类型就行



前端传给后端的日期时间格式，后端可以写一个多格式LocalDateTime反序列化器来处理

## 数字处理

使用BigDecimal类进行处理

## springboot资源处理

从当前类文件所属的resources目录开始获取某个文件的输入流

## 集成日志框架

>[【Spring Boot】Spring Boot日志详情：基于lombok的日志输出_lombok 日志-CSDN博客](https://blog.csdn.net/m0_60353039/article/details/131532602)
>
>[在SpringBoot项目中优雅地记录日志（日志框架选型、SpringBoot默认的日志实现框架、如何使用日志框架、如何切换日志的具体实现框架、与日志相关的配置、记录日志的最佳实践）_springboot日志框架-CSDN博客](https://blog.csdn.net/m0_62128476/article/details/144361802)
>
>[springboot 下mybatis-plus 如何打印sql日志和参数到日志文件_jsqlparsercountoptimize sql=-CSDN博客](https://blog.csdn.net/qq_36407469/article/details/119003229)

springboot自带的日志依赖：`spring-boot-starter-logging` 使用的是logback

- **SLF4J：Simple Logging Facade for Java** 是一个日志门面（抽象层）

- Logback 是 SLF4J 的原生实现、Log4j2 需要进行额外的配置



内置logback的使用方法

- 原始方式：使用private Logger log = LoggerFactory.getLogger(LogbackController.class)
- 使用lombok，直接在类上@Slf4j，然后直接就有log对象可以打印了



将mybatis的sql日志集成到logback中

- mybatisplus的日志，一般用StdLogImpl

- 集成到logback中，log-impl中就改为Slf4jImpl，并且spring配置logging项时配置`com.baomidou.mybatisplus=debug com.sky.mapper=debug` 

  ```yaml
  logging:
    level:
      root: info
      com:
        baomidou:
          mybatisplus: debug
        sky:
          mapper: debug
  
  mybatis-plus:
    configuration:
      log-impl: org.apache.ibatis.logging.slf4j.Slf4jImpl
  ```

## 声明时事务

**当spring容器启动的时候，发现有@EnableTransactionManagement注解，此时会拦截所有bean的创建，扫描看一下bean上是否有@Transaction注解（类、或者父类、或者接口、或者方法中有这个注解都可以），如果有这个注解，spring会通过aop的方式给bean生成代理对象，代理对象中会增加一个拦截器，拦截器会拦截bean中public方法执行，会在方法执行之前启动事务，方法执行完毕之后提交或者回滚事务。稍后会专门有一篇文章带大家看这块的源码。**




## mybatisplus

知识点

- 基本的crud
- 主键生成策略-自动

mybatisplus，设置实体类的主键字段为@TableId(type = IdType.AUTO)时，在mapper执行完插入操作后，会把`生成的主键id`插入的实体类对象的主键字段

```
@TableId(type = IdType.AUTO)
private Long id;
```

### 主键自增策略

如果开启了主键自增（yml/给字段注解），当insert时主键字段为空，就会用主键自增，不为空用你给定的

### 字段填充

像修改日期，添加日期，修改人，添加人，都可以通过aop的思想去自动填充这些字段

使用mybatisplus的字段填充

1. 给公共字段打上`TableField`注解

   ```
   @TableField(fill = FieldFill.UPDATE)
   @TableField(fill = FieldFill.INSERT)
   @TableField(fill = FieldFill.INSERT_UPDATE)
   ```

2. 新建一个类, 实现`MetaObjectHandler`这个接口, 并且将这个类作为bean注入到spring容器中

   ```java
   @Component
   public class AutoFillPublicFiledHandler implements MetaObjectHandler {
       @Override
       public void insertFill(MetaObject metaObject) {
           this.strictInsertFill(metaObject, AutoFillConstant.CREATE_TIME, LocalDateTime.class, LocalDateTime.now());
           this.strictInsertFill(metaObject,AutoFillConstant.CREATE_USER, Long.class, BaseContext.getCurrentId());
       }
   
       @Override
       public void updateFill(MetaObject metaObject) {
           this.strictUpdateFill(metaObject, AutoFillConstant.UPDATE_TIME, LocalDateTime.class, LocalDateTime.now());
           this.strictUpdateFill(metaObject, AutoFillConstant.UPDATE_USER, Long.class, BaseContext.getCurrentId());
       }
   }
   ```



## Api文档

>[Springboot 3项目整合Knife4j接口文档（接口分组详细教程）_springboot3 knife4j-CSDN博客](https://blog.csdn.net/zzm_0525/article/details/140256118)

知识点

- knife4j
- apifox平台

knife4j版本兼容性问题

- springboot 2.x 版本：knife4j 使用的是swagger文档规范
- springboot > 3.x 版本：knife4j 使用的是spring-doc openapi文档规范  注解不一样
  - [Springboot 3项目整合Knife4j接口文档（接口分组详细教程）_springboot3 knife4j-CSDN博客](https://blog.csdn.net/zzm_0525/article/details/140256118)



新版本有兼容性问题

解决方案

- 在全局异常处理器上添加`@Hidden`, 跳过一个bug产生的异常



### 使用统一返回参数格式不显示

>使用这个api文档，肯定时希望在开发接口的时候，同时生成内容完整的接口信息（请求参数，返回参数，每个字段的类型，每个字段是否必须等等），但是我用AjaxResult（统一返回参数格式）时，data属性是Object，knife4j不会把向下转型

[knife4j中响应参数实现嵌套展示_knife4j 响应参数-CSDN博客](https://blog.csdn.net/weixin_43401380/article/details/126877301)

解决方案：

1. 统一返回数据格式 的data字段使用泛型

2. 属性要有getter setter方法



## spring validation

>[Java类属性字段校验（validation的使用）_java validation list-CSDN博客](https://blog.csdn.net/rao991207823/article/details/117001686) 
>
>参数校验返回提示美化：[更简洁的参数校验，使用 SpringBoot Validation 对参数进行校验-腾讯云开发者社区-腾讯云](https://cloud.tencent.com/developer/article/2207507)

```xml
<dependency>
	<groupId>org.springframework.boot</groupId>
	<artifactId>spring-boot-starter-validation</artifactId>
</dependency>
```

### 基本使用

1. 给domain类（dto，entity，vo）属性添加校验注解
2. 在控制层去用`@Valid`或者`@Validated` 
3. 在全局异常处理器中，捕获`MethodArgumentNotValidException`异常

```java
@ExceptionHandler(MethodArgumentNotValidException.class)
public AjaxResult handleMethodArgumentNotValidException(MethodArgumentNotValidException e, HttpServletRequest request){
        Map<String, String> result = new HashMap<>();
        BindingResult bindingResult = e.getBindingResult();//从异常对象中获取验证结果
        log.error("请求[ {} ] {} 的参数校验发生错误", request.getMethod(), request.getRequestURL());
        for (ObjectError objectError : bindingResult.getAllErrors()) {//获取所以的验证错误
            FieldError fieldError = (FieldError) objectError;
            log.error("参数 {} = {} 校验错误：{}", fieldError.getField(), fieldError.getRejectedValue(), fieldError.getDefaultMessage());
            result.put(fieldError.getField(), fieldError.getDefaultMessage());
        }
        return AjaxResult.error("校验错误", result);
    }
```



### Spring 中 @Valid 和 @Validated 注解的区别

>[Spring 中 @Valid 和 @Validated 注解的区别 - spring 中文网](https://springdoc.cn/spring-valid-vs-validated/)

一般用@Valid，分组验证用@Validated



### 分组校验

>[新来的一个同事，把SpringBoot参数校验玩的那叫一个优雅 - 码农Academy - 博客园](https://www.cnblogs.com/coderacademy/p/17994311)

比如新增/编辑用户dto

一个不需要主键，一个需要主键，我还在控制层手写校验，分组校验可以帮我解决不同场景下对同一套dto的校验！！

### 嵌套校验

@Valid和 @Validated

@Valid 注解，是 Bean Validation 所定义，可以添加在普通方法、构造方法、方法参数、方法返回、成员变量上，表示它们需要进行约束校验。

@Validated 注解，是 Spring Validation 锁定义，可以添加在类、方法参数、普通方法上，表示它们需要进行约束校验。同时，@Validated 有 value 属性，支持分组校验。

对于初学者来说，很容易搞混 @Valid 和 @Validated 注解。

① 声明式校验：Spring Validation 仅对 @Validated 注解，实现声明式校验。

② 分组校验：Bean Validation 提供的 @Valid注解，因为没有分组校验的属性，所以无法提供分组校验。此时，我们只能使用 @Validated 注解。

③ 嵌套校验：相比来说，@Valid注解的地方，多了【成员变量】。这就导致，如果有嵌套对象的时候，只能使用@Valid注解。



### 自定义校验

使用场景：比如检验多表的字段时，需要去判断外键是否真正可用，如果dto是一个对象，需要嵌套校验且嵌套的list比较多，自定义校验要执行多次查询数据库效率低下。对于嵌套的自定义批量校验，写一个业务方法专门进行比较好

核心校验：用「通用校验工具类」（批量校验 + 复杂规则） + 「Spring Validation」（自动触发简单规则）；



自定义校验（注解方式）

1. 定义一个注解

   ```java
   @Target({ElementType.FIELD})
   @Retention(RetentionPolicy.RUNTIME)
   @Constraint(validatedBy = CategoryIdValidator.class)
   public @interface ValidCategoryId {
       String message() default "分类ID无效";
       Class<?>[] groups() default {};
       Class<? extends Payload>[] payload() default {};
   }
   ```

2. 实现`ConstraintValidator`接口，实现`isValid`方法 编写具体校验规则

   ```java
   public class CategoryIdValidator implements ConstraintValidator<ValidCategoryId, Long> {
   
       @Resource
       private CategoryMapper categoryMapper;
   
       @Override
       public boolean isValid(Long aLong, ConstraintValidatorContext constraintValidatorContext) {
           //校验category表是否含有当前id
           Category category = categoryMapper.selectOne(Wrappers.lambdaQuery(Category.class)
                   .select(Category::getId, Category::getStatus)
                   .eq(Category::getId, aLong));
           //校验当前id的status
           return category!=null && category.getStatus().equals(StatusConstant.ENABLE);
       }
   }
   ```

   


## 分页插件

pagehelper：好处是不需要给mapperDao添加参数，查询前调用PageHelper.startPage(1,2)就可以，对dao接口代码没有侵入

使用方法

[Mybatis-PageHelper/wikis/zh/HowToUse.md at master · ruiqianyi/Mybatis-PageHelper](https://github.com/ruiqianyi/Mybatis-PageHelper/blob/master/wikis/zh/HowToUse.md)

1. 引入依赖

   ```
   com.github.pagehelper
   pagehelper-spring-boot-starter
   ```

2. 引入就可以开始使用，少量配置即可

3. ```java
   PageHelper.startPage(page, pageSize);//拦截第一个sql查询，查询返回一个特殊Page类型的List实现
   ```

4. ```java
   new PageInfo<>(page); Page可以用于构造PageInfo
   Page和PageInfo都有total，list属性
   ```

5. 



## Redis

[Spring Boot 整合 Redis 全面教程：从配置到使用_springboot 配置redis-CSDN博客](https://blog.csdn.net/weixin_43749805/article/details/131399516)





## 查看依赖冲突

pagehelper，和mybatisplus 存在依赖冲突，将共同的但是版本不一致排除，具体排除思路：要看情况，我在这里把pagehelper的两个依赖排除，用上mybatisplus的两个高版本依赖，pagehelper也支持这两个高版本依赖。（反过来就不行除非降mp的版本）



## 开发规范细节问题

- service最好返回dao（增删改）操作的条数，controller返回这个条数，用于判断操作是否成功

- 涉及其他表的字段，都需要检验。每个表的业务实现类，都去写一个检验自己字段方法，其他业务类导入就能用

- 对于自动递增的字段，在插入前最好设置为空，让mp自己去设置值

- Service 调 Service，Mapper 只给本模块 Service 调

## ubuntu

>[(79 封私信) Ubuntu 24.04上启用 root 用户通过 SSH 和图形界面进行登录 - 知乎](https://zhuanlan.zhihu.com/p/4425571055) 

开启root用户

安装openssh-server

允许root用户登陆ssh

```text
sudo vi   /etc/ssh/sshd_config
找到PermitRootLogin prohibit-password 
改成PermitRootLogin yes
保存并推出

重启sudo systemctl restart ssh
```



### ssh被频繁访问及应对策略

[(79 封私信) 是谁在暴力攻击你的服务器？教你加强 ssh 端口的防护！ - 知乎](https://zhuanlan.zhihu.com/p/447383351)



