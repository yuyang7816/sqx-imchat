package com.sqx.app.index.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.Pattern;
import java.time.LocalDate;

/**
 * @author chengming
 * @since 2025/7/17
 */
@Data
public class UserAnalysisBO {

    @Schema(description = "查询日期")
    private LocalDate findDate;

    @Schema(description = "查询类型 day: 按天查询 month: 按月查询 year: 按年查询")
    private String findType;
}
