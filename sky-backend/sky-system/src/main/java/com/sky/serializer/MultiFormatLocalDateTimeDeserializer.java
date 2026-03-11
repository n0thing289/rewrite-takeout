package com.sky.serializer;

import com.fasterxml.jackson.core.JacksonException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.deser.std.StdDeserializer;

import java.io.IOException;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Arrays;
import java.util.List;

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
