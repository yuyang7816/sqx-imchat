package com.sqx.app.friend.db.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @author chengming
 * @since 2024/7/25
 */
@Data
public class FriendAddBo {
    @Schema(description = "发起人")
    @NotNull(message = "发起人id不能为空")
    private Long fromUserId;

    @Schema(description = "接收人")
    @NotNull(message = "接收人id不能为空")
    private Long toUserId;

    @Schema(description = "验证消息")
    private String message;
}
