package com.sqx.app.withdrawal.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @author chengming
 * @since 2025/6/20
 */
@Data
public class WithdrawalConfirmBo {

    @Schema(description = "申请提现id")
    @NotNull(message = "提现id不能为空")
    private Long id;

    @Schema(description = "拒绝提现理由")
    private String refund;

    @Schema(description = "状态 1通过 -1拒绝")
    private Long state;
}
