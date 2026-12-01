package com.sqx.app.posts.enums;

/**
 * @author chengming
 * @since 2024/7/29
 */
public enum PostsPrivacy {
    /**
     * 0仅自己可见 1仅好友 2公开
     */
    PRIVACY(0, "仅自己可见"),
    FRIEND(1, "仅好友"),
    PUBLICITY(2, "公开"),
    ;

    private final Integer code;
    private final String desc;

    PostsPrivacy(Integer code, String desc) {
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
