package com.sqx.app.group.db.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2025/7/3
 */
@Data
public class GroupKickOutBo {

    @Schema(hidden = true)
    private Long userId;

    @Schema(description = "群组id")
    private Long groupId;

    @Schema(description = "目标用户")
    private Long targetUserId;
}
