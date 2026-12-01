package com.sqx.app.withdrawal.domain.bo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.sqx.common.mybatis.domain.PageParam ;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-20 14:34:30
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class WithdrawalPageBo extends PageParam {

    @Schema(description = "用户id")
    private Long userId;

    @Schema(description = "用户名")
    private String userName;

    @Schema(description = "订单编号")
    private String orderNo;

    @Schema(description = "状态 0待转账 1成功 -1退款")
    private Integer state;

    @Schema(description = "提现方式 1支付宝 2微信")
    private Integer type;

    @Schema(description = "开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime startTime;

    @Schema(description = "结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime endTime;

    @Schema(description = "账户名称")
    private String accountName;

    @Schema(description = "账户")
    private String accountNumber;
}
