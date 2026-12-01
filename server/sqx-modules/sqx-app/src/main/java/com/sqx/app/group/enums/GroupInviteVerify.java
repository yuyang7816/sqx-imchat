package com.sqx.app.group.enums;

/**
 * @author chengming
 * @since 2024/7/26
 */
public enum GroupInviteVerify {

    /**
     * 是否开启邀请验证 0未开启 1开启
     */
    ENABLE(1, "开启"),
    DISABLE(0, "未开启")
    ;

    private final Integer code;
    private final String desc;

    GroupInviteVerify(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public Integer code() {
        return code;
    }

    public String desc() {
        return desc;
    }
}
