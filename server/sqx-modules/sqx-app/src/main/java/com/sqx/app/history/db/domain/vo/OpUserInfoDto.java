package com.sqx.app.history.db.domain.vo;

import lombok.Data;

/**
 * @author chengming
 * @since 2025/6/24
 */
@Data
public class OpUserInfoDto {

    /**
     * 头像
     */
    private String avatar;

    /**
     * 用户名
     */
    private String userName;

    /**
     * 好友备注
     */
    private String remark;
}
