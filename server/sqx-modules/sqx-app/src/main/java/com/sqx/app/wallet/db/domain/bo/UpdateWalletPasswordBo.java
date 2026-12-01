package com.sqx.app.wallet.db.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2025/6/19
 */
@Data
public class UpdateWalletPasswordBo {

    @Schema(description = "用户id", hidden = true)
    private Long userId;

    @Schema(description = "密码")
    private String password;
}
