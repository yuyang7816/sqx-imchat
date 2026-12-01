package com.sqx.app.withdrawal.domain.bo;

import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-20 14:34:30
 */
@Data
public class WithdrawalUpdateBo {

    @Schema(description = "申请提现id")
    private Long id;

    @Schema(description = "用户id")
    private Long userId;

    @Schema(description = "提现金额")
    private BigDecimal amount;

    @Schema(description = "转账时间")
    private String outTime;

    @Schema(description = "订单编号")
    private String orderNo;

    @Schema(description = "状态 0待转账 1成功 -1退款")
    private Integer state;

    @Schema(description = "退款原因")
    private String refund;

    @Schema(description = "提现方式 1支付宝 2微信")
    private Integer type;
}
