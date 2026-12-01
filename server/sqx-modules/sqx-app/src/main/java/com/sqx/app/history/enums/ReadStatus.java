package com.sqx.app.history.enums;

/**
 * @author chengming
 * @since 2024/7/25
 */
public enum ReadStatus {
    /**
     * 阅读状态 0未读 1已读
     */
    READ(1, "已读"),
    UNREAD(0, "未读")
    ;

    private final Integer code;
    private final String desc;

    ReadStatus(Integer code, String desc) {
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
