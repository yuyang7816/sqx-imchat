package com.sqx.app.friend.db.domain.vo;

import com.sqx.domain.db.entity.UserEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2025/6/24
 */
@Data
public class FriendInfoVO extends UserEntity {

    @Schema(description = "好友备注")
    private String remark;
}
