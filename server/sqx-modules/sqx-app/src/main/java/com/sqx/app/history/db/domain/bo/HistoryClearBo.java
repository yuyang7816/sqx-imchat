package com.sqx.app.history.db.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2024/7/26
 */
@Data
public class HistoryClearBo {

    @Schema(description = "用户id")
    private Long userId;

    @Schema(description = "目标id 类型为用户时为用户id，群组是为群组id")
    private Long targetId;

    @Schema(description = "清理类型 1用户 2群组")
    private Integer type;

}
