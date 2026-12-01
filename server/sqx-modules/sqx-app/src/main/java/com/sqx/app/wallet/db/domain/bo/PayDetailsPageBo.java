package com.sqx.app.wallet.db.domain.bo;

import com.sqx.common.mybatis.domain.PageParam ;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-20 15:56:10
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class PayDetailsPageBo extends PageParam {

    @Schema(description = "用户id")
    private Long userId;

    @Schema(description = "用户昵称")
    private String userName;

    @Schema(description = "0待支付 1支付成功 2失败")
    private Integer state;

    @Schema(description = "订单编号")
    private String orderNo;

    @Schema(description = "手机号")
    private String phone;

    @Schema(description = "起始时间")
    private LocalDateTime startTime;

    @Schema(description = "结束时间")
    private LocalDateTime endTime;
}