package com.sqx.app.history.db.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

/**
 * 消息参与者表
 * @TableName im_message_participants
 */
@TableName(value ="im_message_participants")
@Data
public class ImMessageParticipants implements Serializable {

    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 消息ID
     */
    private Long messageId;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 阅读状态 0未读 1已读
     */
    private Integer readStatus;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}