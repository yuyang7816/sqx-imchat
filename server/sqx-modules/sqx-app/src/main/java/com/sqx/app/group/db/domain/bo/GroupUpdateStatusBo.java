package com.sqx.app.group.db.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2024/10/10
 */
@Data
public class GroupUpdateStatusBo {

    private Long id;

    /**
     * 聊天室状态 1正常 2禁用
     */
    @Schema(description = "聊天室状态 1正常 2禁用")
    private Integer status;
}
