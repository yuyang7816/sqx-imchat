package com.sqx.app.history.enums;

/**
 * @author chengming
 * @since 2024/7/25
 */
public enum MessageTargetType {

    /**
     * 消息目标类型 1用户 2群组
     */
    USER(1, "用户"),
    GROUP(2, "群组")
    ;

    private final Integer code;
    private final String desc;

    MessageTargetType(Integer code, String desc) {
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
