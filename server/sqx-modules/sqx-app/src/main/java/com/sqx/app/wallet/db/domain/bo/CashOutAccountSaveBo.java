package com.sqx.app.wallet.db.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2024/7/30
 */
@Data
public class CashOutAccountSaveBo {

    /**
     * 账户类型 1支付宝 2微信
     */
    @Schema(description = "账户类型 1支付宝 2微信")
    private Integer type;

    /**
     * 账户账号
     */
    @Schema(description = "account_number")
    private String accountNumber;

    /**
     * 账户名称
     */
    @Schema(description = "account_name")
    private String accountName;
}
