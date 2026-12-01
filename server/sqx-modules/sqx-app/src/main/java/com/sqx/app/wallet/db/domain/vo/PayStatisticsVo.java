package com.sqx.app.wallet.db.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author chengming
 * @since 2025/7/21
 */
@Data
public class PayStatisticsVo {

    @Schema(description = "名称")
    private String name;

    @Schema(description = "金额")
    private BigDecimal amount;
}
