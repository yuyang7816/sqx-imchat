package com.sqx.app.withdrawal.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDate;

/**
 * @author chengming
 * @since 2025/7/21
 */
@Data
public class WithdrawalStatisticsBo {

    @Schema(description = "查询日期")
    private LocalDate findDate;

    @Schema(description = "查询类型 day: 按天查询 month: 按月查询 year: 按年查询")
    private String findType;
}
