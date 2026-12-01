package com.sqx.app.friend.db.domain.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 好友关系请求表
 * @TableName im_friend_requests
 */
@TableName(value ="im_friend_requests")
@Data
public class ImFriendRequests implements Serializable {
    /**
     * 请求id
     */
    @TableId(type = IdType.AUTO)
    private Long requestId;

    /**
     * 发送请求用户id
     */
    private Long senderUserId;

    /**
     * 接受请求用户id
     */
    private Long receiverUserId;

    /**
     * 状态 0等待验证 1同意 2拒绝
     */
    private Integer status;

    /**
     * 验证消息
     */
    private String message;

    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}