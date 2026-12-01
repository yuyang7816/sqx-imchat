package com.sqx.app.group.db.domain.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 聊天室参与者表
 * @TableName im_room_participants
 */
@TableName(value ="im_room_participants")
@Data
public class ImRoomParticipants implements Serializable {
    /**
     * 聊天室ID
     */
    @Schema(description = "聊天室ID")
    private Long roomId;

    /**
     * 用户ID
     */
    @Schema(description = "用户id")
    private Long userId;

    @Schema(description = "创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}