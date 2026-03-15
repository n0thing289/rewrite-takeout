## Spring Cache

- 是一个框架，实现了基于注解的缓存功能，springcahce只提供了一层底层，可以切换不同的缓存实现（注解是通用的）

- 
- 

## 使用步骤

导入了cache依赖，再导入spring redis的起步依赖，cache框架会自动使用redis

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