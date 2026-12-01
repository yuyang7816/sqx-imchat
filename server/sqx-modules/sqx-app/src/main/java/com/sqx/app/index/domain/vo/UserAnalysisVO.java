package com.sqx.app.index.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2025/7/17
 */
@Data
public class UserAnalysisVO {

    @Schema(description = "总用户")
    private Long userCount;

    @Schema(description = "普通用户")
    private Long ordinaryUserCount;

    @Schema(description = "vip用户")
    private Long vipUserCount;
}
