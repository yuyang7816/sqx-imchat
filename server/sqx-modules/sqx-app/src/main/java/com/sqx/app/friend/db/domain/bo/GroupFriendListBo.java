package com.sqx.app.friend.db.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2025/7/3
 */
@Data
public class GroupFriendListBo {

    @Schema(hidden = true)
    private Long userId;

    @Schema(description = "群组id")
    private String groupId;

    @Schema(description = "好友昵称/备注")
    private String searchKey;
}
