package com.sqx.app.history.db.domain.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 消息内容表
 * @TableName im_messages
 */
@TableName(value ="im_messages")
@Data
public class ImMessages implements Serializable {
    /**
     * 消息ID
     */
    @TableId(type = IdType.AUTO)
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
     * 目标ID
     */
    private Long targetId;

    /**
     * 1用户消息 2群组消息
     */
    private Integer targetType;

    /**
     * 是否已读 0未读 1已读
     */
    private Integer readStatus;

    /**
     * 消息创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    /**
     * 消息最后更新时间
     */
    @TableField(fill = FieldFill.UPDATE)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}