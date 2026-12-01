package com.sqx.app.withdrawal.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author chengming
 * @since 2025/7/21
 */
@Data
public class WithdrawalStatisticsVo {

    @Schema(description = "已提现金额")
    private BigDecimal totalAmount;

    @Schema(description = "总提现次数")
    private Long total;

    @Schema(description = "待转帐次数")
    private Long waitTotal;
}
