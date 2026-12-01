package com.sqx.app.notification.service;

import com.sqx.app.notification.domain.NotifyDeviceData;
import com.sqx.domain.db.entity.MessageInfo;

/**
 * @author chengming
 * @since 2025/6/19
 *
 * 通知服务
 */
public interface NotificationService {

    /**
     * 本系统消息推送
     * @param messageInfo 消息
     */
    void asyncNotifyMessage(MessageInfo messageInfo);

    /**
     * 用户设备弹窗推送
     */
    void asyncNotifyDevice(String title, String body, String cid);
}
