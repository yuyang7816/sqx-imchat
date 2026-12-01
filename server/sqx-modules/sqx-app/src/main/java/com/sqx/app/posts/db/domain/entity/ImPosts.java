package com.sqx.app.posts.db.domain.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 用户动态表
 * @TableName im_posts
 */
@TableName(value ="im_posts")
@Data
public class ImPosts implements Serializable {
    /**
     * 动态id
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 动态所属用户id
     */
    private Long userId;

    /**
     * 动态文本内容
     */
    private String content;

    /**
     * 图片链接，支持多个，以逗号分隔
     */
    private String imgUrl;

    /**
     * 视频链接, 支持多个，以逗号分隔
     */
    private String videoUrl;

    /**
     * 地理位置信息
     */
    private String location;

    /**
     * 0仅自己可见 1仅好友 2公开
     */
    private Integer privacy;

    @TableField(exist = false)
    private String userName;

    @TableField(exist = false)
    private String avatar;

    @TableField(exist = false)
    private String remark;

    /**
     * 动态发布时间
     */
    @TableField(fill = FieldFill.INSERT)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    /**
     * 动态更新时间
     */
    @TableField(fill = FieldFill.UPDATE)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}