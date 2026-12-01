package com.sqx.app.history.db.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author chengming
 * @since 2025/7/30
 */
@Data
public class ChatHistoryVo {

    @Schema(description = "发送用户id")
    private Long senderUserId;

    @Schema(description = "接收用户id")
    private Long receiverUserId;

    @Schema(description = "消息数")
    private Long messageCount;

    @Schema(description = "最新消息时间")
    private LocalDateTime lastMessageTime;

    @Schema(description = "发送用户名称")
    private String senderUserName;

    @Schema(description = "接收用户名称")
    private String receiverUserName;

    @Schema(description = "发送用户头像")
    private String senderAvatar;

    @Schema(description = "接收用户头像")
    private String receiverAvatar;
}
