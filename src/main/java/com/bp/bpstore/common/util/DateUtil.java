package com.bp.bpstore.common.util;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

@Component
@RequiredArgsConstructor
public class DateUtil {

    public LocalDateTime getStringToLocalDateTime(String date, String format) {
        DateTimeFormatter formatPattern = DateTimeFormatter.ofPattern(format);
        return LocalDateTime.parse(date, formatPattern);
    }

    public LocalDateTime getStringToLocalDateTime2(String date, String format) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(format);
        LocalDateTime localDateTime = LocalDateTime.parse(date, formatter);

        ZonedDateTime zonedDateTime = localDateTime.atZone(ZoneId.of("Asia/Seoul"));
        return zonedDateTime.toLocalDateTime();
    }

    public LocalDateTime convertKSTStringToUTC(String dateStr, String format) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(format);

        // KST 기준 LocalDateTime 생성
        LocalDateTime localDateTimeKST = LocalDateTime.parse(dateStr, formatter);

        // KST 기준 ZonedDateTime → UTC 기준 ZonedDateTime
        ZonedDateTime zonedDateTimeKST = localDateTimeKST.atZone(ZoneId.of("Asia/Seoul"));
        ZonedDateTime zonedDateTimeUTC = zonedDateTimeKST.withZoneSameInstant(ZoneId.of("UTC"));

        // 다시 LocalDateTime으로 변환 (DB 비교용)
        return zonedDateTimeUTC.toLocalDateTime();
    }

    public static String convertUTCtoKST(LocalDateTime utcDate, String format) {
        ZonedDateTime utcZdt = utcDate.atZone(ZoneId.of("UTC"));
        ZonedDateTime kstZdt = utcZdt.withZoneSameInstant(ZoneId.of("Asia/Seoul"));
        return kstZdt.format(DateTimeFormatter.ofPattern(format));
    }

}
