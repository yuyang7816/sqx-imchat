package com.sqx.app.history.db.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author chengming
 * @since 2024/7/26
 */
@Data
public class UnreadHistoryListVo {

    @Schema(description = "消息发送者id")
    private Long senderUserId;

    @Schema(description = "消息发送者名称")
    private String senderUserName;

    @Schema(description = "消息发送者头像")
    private String senderUserAvatar;

    @Schema(description = "未读消息列表")
    private List<ImMessagesDto> messagesList;
}
