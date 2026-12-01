package com.sqx.app.history.db.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author chengming
 * @since 2025/6/4
 */
@Data
public class IndexHistoryListVo {

    @Schema(description = "消息ID")
    private Long messageId;

    @Schema(description = "对方用户ID")
    private Long userId;

    @Schema(description = "头像")
    private String avatar;

    @Schema(description = "用户名")
    private String userName;

    @Schema(description = "最后一条消息")
    private String content;

    @Schema(description = "消息时间")
    private String createTime;

    @Schema(description = "消息类型 1普通消息 2表情 3图片 4视频")
    private Integer type;

    @Schema(description = "目标类型 1用户消息 2群组消息")
    private Integer targetType;

    @Schema(description = "目标id")
    private Long targetId;

    @Schema(description = "好友备注")
    private String remark;

    @Schema(description = "消息发送者ID")
    private Long senderUserId;

    @Schema(description = "群名称")
    private String groupName;

    @Schema(description = "前9位群组成员头像")
    private List<String> avatarList;

    @Schema(description = "未读消息数")
    private Long unreadNum;
}
