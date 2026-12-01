package com.sqx.app.wallet.db.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * @author chengming
 * @since 2025/6/23
 */
@Data
public class CheckWalletPasswordBo {

    @Schema(description = "钱包密码")
    @NotBlank(message = "钱包密码不能为空")
    private String password;
}
