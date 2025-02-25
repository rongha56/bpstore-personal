package com.bp.bpstore.common.util;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Component
@RequiredArgsConstructor
public class DateUtil {

    public LocalDateTime getStringToLocalDateTime(String date, String format) {
        DateTimeFormatter formatPattern = DateTimeFormatter.ofPattern(format);
        return LocalDateTime.parse(date, formatPattern);
    }

}
