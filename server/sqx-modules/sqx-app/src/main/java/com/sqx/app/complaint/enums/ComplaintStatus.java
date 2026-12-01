package com.sqx.app.complaint.enums;

/**
 * @author chengming
 * @since 2024/7/29
 */
public enum ComplaintStatus {
    WAIT(1, "等待处理"),
    BLOCK(2, "已封禁"),
    REFUSED(3, "已驳回"),
    PASS(4, "通过但不做处理")
    ;

    private final Integer code;
    private final String desc;

    ComplaintStatus(Integer code, String desc) {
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
