package com.sqx.app.group.db.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @author chengming
 * @since 2024/7/29
 */
@Data
public class GroupRequestsUpdateBo {

    @Schema(description = "群组验证信息id")
    @NotNull(message = "请选择群组验证信息")
    private Long groupRequestsId;

    @Schema(description = "用户id")
    private Long userId;

    @Schema(description = "状态 1待验证 2同意 3拒绝")
    @NotNull(message = "请选择操作")
    private Integer status;

    @Schema(description = "说明")
    private String description;
}
