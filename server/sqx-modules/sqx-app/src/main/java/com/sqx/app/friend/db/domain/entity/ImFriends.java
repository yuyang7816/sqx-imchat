package com.sqx.app.friend.db.domain.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

/**
 * 好友关系表
 * @TableName im_friends
 */
@TableName(value ="im_friends")
@Data
public class ImFriends implements Serializable {
    /**
     * 请求用户id
     */
    private Long userIdFrom;

    /**
     * 接受用户id
     */
    private Long userIdTo;

    /**
     * 接受用户的备注
     */
    private String remark;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}