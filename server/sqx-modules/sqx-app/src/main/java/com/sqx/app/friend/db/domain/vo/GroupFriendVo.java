package com.sqx.app.friend.db.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2025/7/3
 */
@Data
public class GroupFriendVo {

    @Schema(description = "好友信息")
    private FriendInfoVO friendInfo;

    @Schema(description = "是否在群组里")
    private Boolean flag;
}
