package com.sqx.app.wallet.db.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author chengming
 * @since 2024/7/30
 */
@Data
public class CashOutBo {

    @Schema(description = "提现金额")
    private BigDecimal amount;

    @Schema(description = "提现账户类型 1支付宝 2微信")
    private Integer type;

    @Schema(description = "提现账户")
    private String accountNumber;

    @Schema(description = "用户id")
    private Long userId;
}
