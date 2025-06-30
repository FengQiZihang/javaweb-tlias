package com.example.config;

import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import org.springframework.boot.autoconfigure.jackson.Jackson2ObjectMapperBuilderCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Jackson 时间格式化配置——全局配置（适用于所有的 LocalDateTime）
 */
@Configuration
public class JacksonTimeConfig {

    private static final DateTimeFormatter DF =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"); // 定义时间格式化规则

    @Bean
    public Jackson2ObjectMapperBuilderCustomizer timeCustomizer() {
        return builder -> {
            // 全局序列化规则
            builder.serializerByType(LocalDateTime.class,
                    new LocalDateTimeSerializer(DF));
            // 全局反序列化规则
            builder.deserializerByType(LocalDateTime.class,
                    new LocalDateTimeDeserializer(DF));
        };
    }
}

