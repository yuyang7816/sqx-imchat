package com.sqx.app.wallet.enums;

/**
 * @author chengming
 * @since 2025/6/18
 */
public enum UserMoneyDetailsClassify {

    PAYMENT(1, "付款"),
    PROCEEDS(2, "收款"),
    RECHARGE(3, "充值余额"),
    WITHDRAWAL(4, "提现"),

    ;

    private Integer code;
    private String desc;

    UserMoneyDetailsClassify(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public Integer getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }
}
