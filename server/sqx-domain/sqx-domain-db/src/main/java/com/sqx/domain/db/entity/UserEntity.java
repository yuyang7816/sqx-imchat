package com.sqx.domain.db.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;


/**
 * 用户
 *
 */
@Data
@Schema(description = "用户")
@TableName("tb_user")
public class UserEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 用户ID
     */
    @Schema(description = "用户id")
    @TableId(type = IdType.AUTO,value = "user_id")
    private Long userId;
    /**
     * 用户名
     */
    @Schema(description = "用户名")
    @TableField("user_name")
    private String userName;

    /**
     * 手机号
     */
    @Schema(description = "手机号")
    private String phone;

    /**
     * 头像
     */
    @Schema(description = "头像")
    private String avatar;

    /**
     * 性别 1男 2女
     */
    @Schema(description = "性别 1男 2女")
    private Integer sex;
    /**
     * 年龄
     */
    @Schema(description = "年龄")
    private Integer age;

    /**
     * 微信小程序openid
     */
    @Schema(description = "微信小程序openid")
    @TableField("open_id")
    private String openId;

    /**
     * 微信app openid
     */
    @Schema(description = "微信公众号openid")
    @TableField("wx_open_id")
    private String wxOpenId;

    /**
     * 密码
     */
    private String password;

    /**
     * 创建时间
     */
    @TableField("create_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @TableField("update_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;

    /**
     * 苹果id
     */
    @TableField("apple_id")
    private String appleId;

    /**
     * 手机类型 1安卓 2ios
     */
    @TableField("sys_phone")
    private Integer sysPhone;

    /**
     * 状态 1正常 2禁用
     */
    private Integer status;

    /**
     * 来源 app jsapi小程序 h5公众号
     */
    private String platform;

    /**
     * 积分
     */
    //private Integer jifen;

    /**
     * 邀请码
     */
    @TableField("invitation_code")
    private String invitationCode;

    /**
     * 邀请人邀请码
     */
    @TableField("inviter_code")
    private String inviterCode;

    /**
     * 设备推送cid
     */
    private String cid;

    private String zhiFuBao;

    private String zhiFuBaoName;

    //private Integer isAuthentication;

    @TableField(exist = false)
    private Integer isEnterpriseAuthentication;

    @TableField(exist = false)
    private BigDecimal rate;

    /**
     * 是否接受消息推送 1是 2否
     */
    private Integer isSendMsg;


    private String wxImg;


    private String msg;

    @TableField(exist = false)
    private String money;

    private Integer isVip;

    @TableField(exist = false)
    private Integer followCount;

    private LocalDateTime vipEndTime;
    @TableField(exist = false)
    private Integer statuss;
    @TableField(exist = false)
    private boolean real;
    /**
     * 用户类型 0未认证 1普通用户 2企业用户
     */
    @TableField(exist = false)
    private Integer userType;

    @TableField(exist = false)
    private String salt;

    @Schema(description = "个性签名")
    private String signature;

    @Schema(description = "备注")
    @TableField(exist = false)
    private String remark;

    @Schema(description = "是否为好友 true=是 false=否")
    @TableField(exist = false)
    private Boolean isFriend;
}
