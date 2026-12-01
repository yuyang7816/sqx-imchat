package com.sqx.app.wallet.db.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author chengming
 * @since 2024/8/2
 */
@Data
public class TopUpBo {

    @Schema(description = "用户id")
    private Long userId;

    @Schema(description = "金额")
    private BigDecimal amount;
}
