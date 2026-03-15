package com.sky;

import lombok.extern.slf4j.Slf4j;
import org.mybatis.spring.annotation.MapperScan;
import org.mybatis.spring.annotation.MapperScans;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;

/**
 * Hello world!
 */
@Slf4j
@EnableCaching
@EnableTransactionManagement
@MapperScans(@MapperScan({"com.sky.mapper"}))
@SpringBootApplication
public class SkyApplication {
    public static void main(String[] args) throws InterruptedException, IOException {
        ConfigurableApplicationContext applicationContext = SpringApplication.run(SkyApplication.class, args);
        //调用自动打印api文档函数
        autoConsoleAPIDoc(applicationContext.getEnvironment());
        temp();
    }

    public static void temp() throws IOException {
//        Long maxValue = 2147483647 + 1L;//2147483647
//        //9223372036854775807
//        String token = JWTUtil.generate(Map.of(JWTProperties.EMP_ID, maxValue));
//        Map<String, Object> claims = JWTUtil.getClaimsByVerified(token);
//        System.out.println(claims.get(JWTProperties.EMP_ID).getClass());

//        System.out.println(JWTProperties.SECRET_KEY);
//        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream("D:\\28927\\Pictures\\OIP-C.jfif"));
//        byte[] bytes = bufferedInputStream.readAllBytes();
//        AliOSSUtils.upload(bytes, "OIP-C.jfif");
    }

    /**
     * 每次都要自己输入api文档地址很不方便
     * 这个函数执行后会自动在控制台打印api文档地址
     */
    public static void autoConsoleAPIDoc(ConfigurableEnvironment env) {
        //ConfigurableEnvironment env = SpringApplication.run(AtricBlogServerApplication.class, args).getEnvironment();

        String property = env.getProperty("spring.application.name");
        String hostAddress;  // 获取主机地址
        try {
            hostAddress = InetAddress.getLocalHost().getHostAddress();
        } catch (UnknownHostException e) {
            hostAddress = "127.0.0.1";
            log.warn("无法获取主机IP,使用默认地址: 127.0.0.1");
        }
        String serverPort = env.getProperty("server.port");

        //原始项目接口文档
        String sky_admin = "sky-admin-apidoc";
        String sky_user = "sky-user-apidoc";
        log.info("""
                    \r----------------------------------------------------------
                    Application '{}' is running Success!
                    接口文档访问地址:
                    本地Knife4j地址:   http://localhost:{}/doc.html
                    外部Swagger地址:   http://{}:{}/swagger-ui/index.html
                    原始 管理端 地址:   http://localhost:{}/{}.html (苍穹外卖-管理端接口.html)
                    原始 用户端 地址:   http://localhost:{}/{}.html (苍穹外卖-用户端接口.html)
                    配置文件:   {}
                    ----------------------------------------------------------""",
                property,
                serverPort,
                hostAddress, serverPort,
                serverPort,sky_admin,
                serverPort,sky_user,
                env.getActiveProfiles());
//————————————————
//        版权声明：本文为CSDN博主「桃吱咬咬_」的原创文章，遵循CC 4.0 BY-SA版权协议，转载请附上原文出处链接及本声明。
//        原文链接：https://blog.csdn.net/zzm_0525/article/details/140256118
    }
}