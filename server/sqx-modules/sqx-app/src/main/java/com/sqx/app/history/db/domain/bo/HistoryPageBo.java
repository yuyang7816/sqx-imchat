package com.sqx.app.history.db.domain.bo;

import com.sqx.common.mybatis.domain.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @author chengming
 * @since 2024/10/11
 */
@Data
public class HistoryPageBo extends PageParam {

    @Schema(description = "用户ID")
    private Long userId;

    /**
     * 用户名称
     */
    @Schema(description = "用户名称")
    private String userName;

    /**
     * 消息类型 1普通消息 2表情 3图片 4视频
     */
    @Schema(description = "消息类型 1普通消息 2表情 3图片 4视频")
    private Integer type;

    /**
     * 发送者用户ID
     */
    @Schema(description = "发送者用户ID")
    private Long senderUserId;

    /**
     * 1用户消息 2群组消息
     */
    @Schema(description = "1用户消息 2群组消息")
    @NotNull(message = "消息类型不能为空")
    private Integer targetType;

    @Schema(description = "好友ID")
    private Long targetId;

    @Schema(description = "聊天记录搜索key")
    private String content;
}
