package com.sqx.app.notification.domain;

import lombok.Data;

/**
 * @author chengming
 * @since 2025/6/19
 */
@Data
public class NotifyDeviceData {

    private String appId;

    private String appKey;

    private String masterSecret;

    private String clickType;

    private String url;

    /**
     * 标题
     */
    private String title;

    /**
     * 内容
     */
    private String body;

    /**
     * 用户cid
     */
    private String cid;
}
