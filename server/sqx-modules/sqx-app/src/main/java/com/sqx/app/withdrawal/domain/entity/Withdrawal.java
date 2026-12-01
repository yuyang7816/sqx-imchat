package com.sqx.app.withdrawal.domain.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-20 14:34:30
 */
@Getter
@Setter
@TableName("withdrawal")
@Schema(name = "Withdrawal", description = "")
public class Withdrawal implements Serializable {

    private static final long serialVersionUID = 1L;
    @Schema(description = "申请提现id")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @Schema(description = "用户id")
    @TableField("user_id")
    private Long userId;

    @Schema(description = "提现金额")
    @TableField("amount")
    private BigDecimal amount;

    @Schema(description = "实际到账金额")
    @TableField("out_amount")
    private BigDecimal outAmount;

    @Schema(description = "平台服务费")
    @TableField("service_fee")
    private BigDecimal serviceFee;

    @Schema(description = "转账时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField("out_time")
    private LocalDateTime outTime;

    @Schema(description = "订单编号")
    @TableField("order_no")
    private String orderNo;

    @Schema(description = "状态 0待转账 1成功 -1退款 2拒绝")
    @TableField("state")
    private Integer state;

    @Schema(description = "退款原因")
    @TableField("refund")
    private String refund;

    @Schema(description = "提现方式 1支付宝 2微信")
    @TableField("type")
    private Integer type;

    @Schema(description = "账户名称")
    @TableField("account_name")
    private String accountName;

    @Schema(description = "账户账号")
    @TableField("account_number")
    private String accountNumber;

    @Schema(description = "申请时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @Schema(description = "更新时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "update_time", fill = FieldFill.UPDATE)
    private LocalDateTime updateTime;

}
