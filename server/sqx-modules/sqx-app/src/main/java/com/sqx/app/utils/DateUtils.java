package com.sqx.app.utils;

import org.apache.commons.lang3.StringUtils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.TemporalAdjusters;
import java.util.Objects;

/**
 * @author chengming
 * @since 2025/7/21
 */
public class DateUtils {

    /**
     * 获取起始时间
     * @param findDate 日期
     * @param findType 类型 day、month、year
     * @return 起始时间
     */
    public static StartAndEndTime getStartAndEndTime(LocalDate findDate, String findType) {
        if (StringUtils.isBlank(findType)) {
            return null;
        }

        if (Objects.equals("day", findType)) {
            // 获取今日起始时间
            LocalDateTime dayStartTime = LocalDateTime.of(findDate, LocalTime.MIN);
            // 获取今日结束时间
            LocalDateTime dayEndTime = LocalDateTime.of(findDate, LocalTime.MAX);

            StartAndEndTime startAndEndTime = new StartAndEndTime();
            startAndEndTime.setStartTime(dayStartTime);
            startAndEndTime.setEndTime(dayEndTime);
            return startAndEndTime;
        }

        if (Objects.equals("month", findType)) {
            // 获取当前日期和时间
            LocalDateTime currentDateTime = LocalDateTime.of(findDate, LocalTime.MIN);
            // 获取本月的第一天
            LocalDateTime firstDayOfMonth = currentDateTime
                    .with(TemporalAdjusters.firstDayOfMonth())
                    .toLocalDate()
                    .atStartOfDay();
            // 获取本月的最后一天
            LocalDateTime lastDayOfMonth = currentDateTime
                    .with(TemporalAdjusters.lastDayOfMonth())
                    .with(LocalTime.MAX);

            StartAndEndTime startAndEndTime = new StartAndEndTime();
            startAndEndTime.setStartTime(firstDayOfMonth);
            startAndEndTime.setEndTime(lastDayOfMonth);
            return startAndEndTime;
        }

        if (Objects.equals("year", findType)) {
            // 获取当前日期和时间
            LocalDateTime currentDateTime = LocalDateTime.of(findDate, LocalTime.MIN);
            // 获取本年的第一天
            LocalDateTime firstDayOfYear = currentDateTime
                    .with(TemporalAdjusters.firstDayOfYear())
                    .toLocalDate()
                    .atStartOfDay();
            // 获取本年的最后一天
            LocalDateTime lastDayOfYear = currentDateTime
                    .with(TemporalAdjusters.lastDayOfYear())
                    .with(LocalTime.MAX);

            StartAndEndTime startAndEndTime = new StartAndEndTime();
            startAndEndTime.setStartTime(firstDayOfYear);
            startAndEndTime.setEndTime(lastDayOfYear);
            return startAndEndTime;
        }

        return null;
    }
}
