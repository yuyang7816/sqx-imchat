package com.sqx.app.complaint.db.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * @author chengming
 * @since 2024/8/5
 */
@Data
public class ImFriendRequestsVo implements Serializable {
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
     * 验证消息
     */
    private String message;

    /**
     * 状态 0等待验证 1同意 2拒绝
     */
    private Integer status;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    /**
     * 用户名称
     */
    private String userName;

    /**
     * 用户头像
     */
    private String avatar;
}
