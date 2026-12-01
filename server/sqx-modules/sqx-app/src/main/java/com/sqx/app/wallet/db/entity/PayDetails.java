package com.sqx.app.wallet.db.entity;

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
 * 用户支付详情
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-20 15:56:10
 */
@Getter
@Setter
@TableName("pay_details")
@Schema(name = "PayDetails", description = "用户支付详情")
public class PayDetails implements Serializable {

    private static final long serialVersionUID = 1L;
    @Schema(description = "充值id")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @Schema(description = "用户id")
    @TableField("user_id")
    private Long userId;

    @Schema(description = "支付平台 1微信 2支付宝 3paypal 4stripe 5余额")
    @TableField("platform")
    private Integer platform;

    @Schema(description = "支付类型 应用：APP 网页：WEB 小程序：JSAPI")
    @TableField("trade_type")
    private String tradeType;

    @Schema(description = "订单编号")
    @TableField("order_no")
    private String orderNo;

    @Schema(description = "第三方平台支付流水号")
    @TableField("trade_no")
    private String tradeNo;

    @Schema(description = "金额")
    @TableField("amount")
    private BigDecimal amount;

    @Schema(description = "业务类型 vip: 购买会员 recharge: 充值余额")
    @TableField("business_type")
    private String businessType;

    @Schema(description = "0待支付 1支付成功 2失败")
    @TableField("state")
    private Integer state;

    @Schema(description = "支付时间")
    @TableField("pay_time")
    private LocalDateTime payTime;

    @Schema(description = "备注")
    @TableField("remark")
    private String remark;

    @Schema(description = "创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @Schema(description = "更新时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "update_time", fill = FieldFill.UPDATE)
    private LocalDateTime updateTime;

    @Schema(description = "扩展字段")
    @TableField("extend")
    private String extend;

}
