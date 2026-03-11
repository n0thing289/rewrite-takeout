package com.sky.config;

import com.fasterxml.jackson.databind.module.SimpleModule;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import com.sky.serializer.MultiFormatLocalDateTimeDeserializer;
import org.springframework.boot.autoconfigure.jackson.Jackson2ObjectMapperBuilderCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * 全局Jackson配置，适配LocalDateTime的自定义格式
 */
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
            builder.simpleDateFormat("yyyy-MM-dd HH:mm:ss");
        };
    }
}
