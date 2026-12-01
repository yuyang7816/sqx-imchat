package com.sqx.app.wallet.db.domain.bo;

import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

import javax.validation.constraints.NotNull;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-20 15:56:10
 */
@Data
public class PayDetailsInfoBo {

    @Schema(description = "充值id")
    @NotNull(message = "id不能为空")
    private Long id;

}
