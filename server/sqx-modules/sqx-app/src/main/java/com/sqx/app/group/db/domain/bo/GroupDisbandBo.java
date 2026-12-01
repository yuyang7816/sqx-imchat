package com.sqx.app.group.db.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2024/7/26
 */
@Data
public class GroupDisbandBo {

    @Schema(description = "用户id")
    private Long userId;

    @Schema(description = "群组id")
    private Long groupId;
}
