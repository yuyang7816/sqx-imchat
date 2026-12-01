package com.sqx.app.wallet.db.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

/**
 * @author chengming
 * @since 2024/8/2
 */
@Data
public class PayWithQrCodeBo {
    @Schema(description = "对方账户")
    private String reciprocalAccountNumber;

    @Schema(description = "对方账户名称")
    private String reciprocalAccountName;

    @Schema(description = "金额")
    @Min(value = 0, message = "金额不能小于0")
    private BigDecimal amount;

    @Schema(description = "对方用户id")
    @NotNull(message = "对方用户id不能为空")
    private Long reciprocalUserId;

    @Schema(description = "钱包密码")
    private String password;

    @Schema(hidden = true)
    private Long userId;
}
