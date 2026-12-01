package com.sqx.app.friend.db.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2025/6/3
 */
@Data
public class FriendSearchBo {

    @Schema(description = "用户id", hidden = true)
    private Long userId;

    @Schema(description = "搜索key 支持用户名、昵称、手机号、id")
    private String key;
}
