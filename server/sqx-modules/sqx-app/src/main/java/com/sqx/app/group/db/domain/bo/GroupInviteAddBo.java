package com.sqx.app.group.db.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author chengming
 * @since 2024/7/26
 */
@Data
public class GroupInviteAddBo {

    @Schema(description = "群组id")
    private Long groupId;

    @Schema(description = "邀请人id")
    private Long userId;

    @Schema(description = "用户id列表")
    private List<Long> userIdList;
}
