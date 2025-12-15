package com.sky.config;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Knife4jConfig {

    /**
     * api简介信息
     *
     * @return swagger3
     */
    @Bean
    public OpenAPI Swagger3() {
        return new OpenAPI()
                .info(new Info()
                        .title("sky后台管理系统服务接口")
                        .description("sky后台管理系统服务接口文档...") // 描述
                        .version("1.0.0") // 版本号
                        .termsOfService("https://doc.xiaominfo.com") // 服务条款
                        .contact(new Contact().name("n0thing289").url("https://github.com/Patrick-Luo-THR").email("patrick.luo@163.com")) // 联系人信息
                        .license(new License().name("Apache 2.0").url("https://www.apache.org/licenses/LICENSE-2.0.html"))) // 许可证信息
                .externalDocs(new ExternalDocumentation().description("sky后台管理系统外部文档").url("https://springshop.wiki.github.org/docs"));
    }
}
