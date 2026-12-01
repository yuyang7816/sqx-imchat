package com.sqx.domain.db.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 动态点赞表
 * @TableName im_like
 */
@TableName(value ="im_like")
@Data
public class ImLike implements Serializable {
    /**
     * 点赞id
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 动态id
     */
    private Long postId;

    /**
     * 用户id
     */
    private Long userId;

    /**
     * 是否已读 0未读 1已读
     */
    private Integer readStatus;

    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @TableField(fill = FieldFill.UPDATE)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}