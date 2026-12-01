package com.sqx.app.wallet.db.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.*;
import java.math.BigDecimal;

/**
 * @author chengming
 * @since 2025/7/17
 */
@Data
public class UpdateUserMoneyBO {

    @Schema(description = "用户id")
    @NotNull(message = "用户id不能为空")
    private Long userId;

    @Schema(description = "金额")
    @NotNull(message = "金额不能为空")
    @Min(value = 0, message = "金额不能小于0")
    @Max(value = Integer.MAX_VALUE, message = "金额不能大于" + Integer.MAX_VALUE)
    private BigDecimal amount;

    @Schema(description = "操作: incr: 增加 decr: 减少")
    @NotBlank(message = "操作不能为空")
    @Pattern(regexp = "incr|decr", message = "操作: incr: 增加 decr: 减少")
    private String opt;
}
