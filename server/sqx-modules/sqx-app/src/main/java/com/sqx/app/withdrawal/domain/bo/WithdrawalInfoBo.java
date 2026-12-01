package com.sqx.app.withdrawal.domain.bo;

import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

import javax.validation.constraints.NotNull;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-20 14:34:30
 */
@Data
public class WithdrawalInfoBo {

    @Schema(description = "申请提现id")
    @NotNull(message = "id不能为空")
    private Long id;

}
