package com.sqx.app.notification.service.impl;

import com.sqx.app.base.utils.SysConfigUtil;
import com.sqx.app.notification.domain.NotifyDeviceData;
import com.sqx.app.notification.event.NotificationDeviceEvent;
import com.sqx.app.notification.event.NotificationMessageEvent;
import com.sqx.app.notification.service.NotificationService;
import com.sqx.common.core.utils.SpringContextHolder;
import com.sqx.domain.db.entity.MessageInfo;
import org.springframework.stereotype.Service;

/**
 * @author chengming
 * @since 2025/6/19
 */
@Service
public class NotificationServiceImpl implements NotificationService {


    @Override
    public void asyncNotifyMessage(MessageInfo messageInfo) {
        NotificationMessageEvent notificationMessageEvent = new NotificationMessageEvent(this, messageInfo);
        SpringContextHolder.publishEvent(notificationMessageEvent);
    }

    @Override
    public void asyncNotifyDevice(String title, String body, String cid) {
        String appId = SysConfigUtil.getConfigValue("getui_app_id");
        String appKey = SysConfigUtil.getConfigValue("getui_app_key");
        String masterSecret = SysConfigUtil.getConfigValue("getui_master_secret");
        String domain = SysConfigUtil.getConfigValue("sys_h5_domain");

        NotifyDeviceData notifyDeviceData = new NotifyDeviceData();
        notifyDeviceData.setAppId(appId);
        notifyDeviceData.setAppKey(appKey);
        notifyDeviceData.setMasterSecret(masterSecret);
        notifyDeviceData.setTitle(title);
        notifyDeviceData.setBody(body);
        notifyDeviceData.setClickType("startapp");
        notifyDeviceData.setUrl(domain);
        notifyDeviceData.setCid(cid);

        NotificationDeviceEvent notificationDeviceEvent = new NotificationDeviceEvent(this, notifyDeviceData);
        SpringContextHolder.publishEvent(notificationDeviceEvent);
    }
}
