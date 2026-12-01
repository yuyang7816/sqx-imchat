package com.sqx.app.withdrawal.domain.bo;

import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

import javax.validation.constraints.NotBlank;
import java.math.BigDecimal;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-20 14:34:30
 */
@Data
public class WithdrawalSaveBo {
    @Schema(description = "提现金额")
    private BigDecimal amount;

    @Schema(description = "提现方式 1支付宝 2微信")
    private Integer type;

    @Schema(description = "钱包密码")
    @NotBlank(message = "钱包密码不能为空")
    private String password;

}
