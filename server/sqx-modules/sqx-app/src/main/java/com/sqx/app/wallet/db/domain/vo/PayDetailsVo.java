package com.sqx.app.wallet.db.domain.vo;

import com.sqx.app.wallet.db.entity.PayDetails;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-20 15:56:10
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class PayDetailsVo extends PayDetails{

    @Schema(description = "用户名")
    private String userName;

    @Schema(description = "用户头像")
    private String avatar;

    @Schema(description = "手机号")
    private String phone;
}
