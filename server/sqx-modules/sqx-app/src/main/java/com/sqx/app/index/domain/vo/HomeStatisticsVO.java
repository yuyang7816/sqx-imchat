package com.sqx.app.index.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2025/7/17
 */
@Data
public class HomeStatisticsVO {
    @Schema(description = "总用户数")
    private Long userCount;

    @Schema(description = "今日新增用户")
    private Long dayUserCount;

    @Schema(description = "本月新增用户")
    private Long monthUserCount;

    @Schema(description = "本年新增用户")
    private Long yearUserCount;
}
