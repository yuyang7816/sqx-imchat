package com.sqx.app.wallet.db.domain.bo;

import com.sqx.common.mybatis.domain.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2024/7/23
 */
@Data
public class UserMoneyDetailsBO extends PageParam {

    @Schema(description = "用户Id")
    private Long userId;

    @Schema(description = "用户名")
    private String userName;

    @Schema(description = "用途 1付款 2收款 3充值余额 4提现")
    private Integer classify;

    @Schema(description = "类型 1增加 2减少")
    private Integer type;

    @Schema(description = "状态 1待支付 2已到账 3取消")
    private Integer state;
}
