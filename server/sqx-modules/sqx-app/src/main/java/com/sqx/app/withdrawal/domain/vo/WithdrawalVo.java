package com.sqx.app.withdrawal.domain.vo;

import com.sqx.app.withdrawal.domain.entity.Withdrawal;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-20 14:34:30
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class WithdrawalVo extends Withdrawal{

    @Schema(description = "用户名")
    private String username;
}
