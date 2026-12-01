package com.sqx.common.shiro.utils;

import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;

/**
 * @author chengming
 * @since 2025/6/20
 */
public class UserContextHolder {

    /**
     * 获取app用户id
     * @return app用户id
     */
    public static Long getAppUserId() {
        RequestAttributes attributes = RequestContextHolder.getRequestAttributes();
        if (null == attributes) {
            return null;
        }

        Object attrValue = attributes.getAttribute("userId", RequestAttributes.SCOPE_REQUEST);
        if (null == attrValue) {
            return null;
        }

        return Long.parseLong(attrValue.toString());
    }
}
