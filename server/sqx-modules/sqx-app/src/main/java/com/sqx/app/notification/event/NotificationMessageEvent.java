package com.sqx.app.notification.event;

import com.sqx.common.core.event.AbstractEvent;
import com.sqx.common.core.utils.SpringContextHolder;
import com.sqx.domain.db.entity.MessageInfo;
import com.sqx.domain.db.service.IMessageInfoService;
import lombok.extern.slf4j.Slf4j;

/**
 * @author chengming
 * @since 2025/6/19
 *
 * 异步通知用户消息事件
 * 用来通知本系统的消息
 */
@Slf4j
public class NotificationMessageEvent extends AbstractEvent {

    private final MessageInfo messageInfo;
    
    public NotificationMessageEvent(Object source, MessageInfo messageInfo) {
        super(source);
        this.messageInfo = messageInfo;
    }

    @Override
    public void execute() throws InterruptedException {
        log.info("接收到用户通知事件");

        IMessageInfoService messageInfoService = SpringContextHolder.getBean(IMessageInfoService.class);
        messageInfoService.save(messageInfo);

        log.info("用户通知事件处理完成");
    }
}
