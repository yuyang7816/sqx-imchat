package com.sqx.app.group.enums;

/**
 * @author chengming
 * @since 2024/8/5
 */
public enum GroupStatus {
    /**
     * 聊天室状态 1正常 2禁用
     */
    ENABLE(1, "等待验证"),
    DISABLE(2, "已同意"),
    ;

    private final Integer code;
    private final String desc;

    GroupStatus(Integer code, String desc) {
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
