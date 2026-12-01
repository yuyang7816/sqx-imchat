package com.sqx.app.notification.event;

import com.sqx.app.notification.domain.NotifyDeviceData;
import com.sqx.app.notification.utils.GetuiPushUtil;
import com.sqx.common.core.event.AbstractEvent;
import lombok.extern.slf4j.Slf4j;

/**
 * @author chengming
 * @since 2025/6/19
 * 异步弹窗通知事件
 * 用来给用户终端推送弹窗通知
 */
@Slf4j
public class NotificationDeviceEvent extends AbstractEvent {
    private final NotifyDeviceData notifyDeviceData;

    public NotificationDeviceEvent(Object source, NotifyDeviceData notifyDeviceData) {
        super(source);
        this.notifyDeviceData = notifyDeviceData;
    }

    @Override
    public void execute() throws InterruptedException {
        log.info("接收到用户设备弹窗推送事件");
        GetuiPushUtil.push(
                notifyDeviceData.getAppId(),
                notifyDeviceData.getAppKey(),
                notifyDeviceData.getMasterSecret(),
                notifyDeviceData.getTitle(),
                notifyDeviceData.getBody(),
                notifyDeviceData.getClickType(),
                notifyDeviceData.getUrl(),
                notifyDeviceData.getCid()
        );
        log.info("用户设备弹窗推送事件处理完成");
    }
}
