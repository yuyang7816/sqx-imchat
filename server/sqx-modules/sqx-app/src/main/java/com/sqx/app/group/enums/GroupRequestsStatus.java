package com.sqx.app.group.enums;

/**
 * @author chengming
 * @since 2024/7/29
 */
public enum GroupRequestsStatus {

    /**
     * 1待验证 2同意 3拒绝
     */
    WAIT(1, "等待验证"),
    PASSED(2, "已同意"),
    REFUSED(3, "已拒绝")
    ;

    private final Integer code;
    private final String desc;

    GroupRequestsStatus(Integer code, String desc) {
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
