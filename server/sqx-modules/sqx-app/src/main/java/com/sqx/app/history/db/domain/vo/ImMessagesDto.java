package com.sqx.app.history.db.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author chengming
 * @since 2024/7/26
 */
@Data
public class ImMessagesDto {

    /**
     * 消息ID
     */
    private Long id;

    /**
     * 消息内容
     */
    private String content;

    /**
     * 消息类型 1普通消息 2表情 3图片 4视频
     */
    private Integer type;

    /**
     * 发送者用户ID
     */
    private Long senderUserId;

    /**
     * 发送者用户名称
     */
    private String senderUserName;

    /**
     * 发送者用户头像
     */
    private String senderUserAvatar;

    /**
     * 1用户消息 2群组消息
     */
    private Integer targetType;

    /**
     * 消息创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    /**
     * 消息最后更新时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;
}
