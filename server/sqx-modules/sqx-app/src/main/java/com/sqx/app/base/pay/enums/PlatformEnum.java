package com.sqx.app.base.pay.enums;

/**
 * @author chengming
 * @since 2025/4/22
 */
public enum PlatformEnum {
    ALI("1", "支付宝"),
    WX("2", "微信"),
    PAYPAL("3", "paypal"),
    STRIPE("4", "stripe"),
    ;

    private final String code;
    private final String desc;

    PlatformEnum(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public String getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }
}
