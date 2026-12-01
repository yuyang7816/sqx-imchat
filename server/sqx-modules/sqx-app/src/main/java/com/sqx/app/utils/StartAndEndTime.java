package com.sqx.app.utils;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author chengming
 * @since 2025/7/17
 */
@Data
public class StartAndEndTime {

    private LocalDateTime startTime;

    private LocalDateTime endTime;
}
