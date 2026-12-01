package com.sqx.app.friend.enums;

/**
 * @author chengming
 * @since 2024/7/25
 */
public enum FriendRequestsStatus {
    /**
     * 好友请求状态 0等待验证 1同意 2拒绝
     */
    WAIT(0, "等待验证"),
    PASS(1, "同意"),
    REFUSE(2, "拒绝")
    ;

    private final Integer code;
    private final String desc;

    FriendRequestsStatus(Integer code, String desc) {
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
