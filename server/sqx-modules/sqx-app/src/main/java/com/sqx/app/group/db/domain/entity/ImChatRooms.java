package com.sqx.app.group.db.domain.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 聊天室表（群聊）
 * @TableName im_chat_rooms
 */
@TableName(value ="im_chat_rooms")
@Data
public class ImChatRooms implements Serializable {
    /**
     * 聊天室ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 聊天室名称
     */
    @Schema(description = "聊天室名称")
    private String name;

    /**
     * 聊天室拥有者用户id（群主）
     */
    @Schema(description = "聊天室拥有者用户id（群主）")
    private Long ownerUserId;

    /**
     * 是否开启邀请验证 0未开启 1开启
     */
    @Schema(description = "是否开启邀请验证 0未开启 1开启")
    private Integer inviteVerify;

    /**
     * 群组二维码
     */
    @Schema(description = "群组二维码")
    private String qrCode;

    /**
     * 群组公告
     */
    @Schema(description = "群组公告")
    private String notice;

    /**
     * 群组公告图片
     */
    @Schema(description = "群组公告图片")
    private String noticeImg;

    /**
     * 聊天室状态 1正常 2禁用
     */
    @Schema(description = "聊天室状态 1正常 2禁用")
    private Integer status;

    /**
     * 聊天室创建时间
     */
    @Schema(description = "聊天室创建时间")
    @TableField(fill = FieldFill.INSERT)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    /**
     * 聊天室最后更新时间
     */
    @Schema(description = "聊天室最后更新时间")
    @TableField(fill = FieldFill.UPDATE)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}