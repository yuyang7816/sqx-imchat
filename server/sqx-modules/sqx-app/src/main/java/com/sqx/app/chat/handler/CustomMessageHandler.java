package com.sqx.app.chat.handler;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.sqx.app.group.db.domain.entity.ImRoomParticipants;
import com.sqx.app.group.db.service.IImRoomParticipantsService;
import com.sqx.app.history.db.domain.entity.ImMessageParticipants;
import com.sqx.app.history.db.domain.entity.ImMessages;
import com.sqx.app.history.db.service.IImMessageParticipantsService;
import com.sqx.app.history.db.service.IImMessagesService;
import com.sqx.app.history.enums.ReadStatus;
import com.sqx.common.websocket.domain.MessageDto;
import com.sqx.common.websocket.handler.ICustomMessageHandler;
import com.sqx.common.websocket.utils.WebSocketUtils;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author chengming
 * @since 2025/6/4
 */
@Component
public class CustomMessageHandler implements ICustomMessageHandler {

    @Resource
    private IImMessagesService iImMessagesService;
    @Resource
    private IImMessageParticipantsService iImMessageParticipantsService;
    @Resource
    private IImRoomParticipantsService iImRoomParticipantsService;

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void sendMessage(MessageDto messageDto) {
        ImMessages imMessages = convertMessage(messageDto);
        iImMessagesService.save(imMessages);

        // 群组消息添加参与者
        if (2 == messageDto.getTargetType()) {
            saveMessageParticipants(imMessages, messageDto);
        }
    }

    private void saveMessageParticipants(ImMessages imMessages, MessageDto messageDto) {
        // 查询群组成员
        QueryWrapper<ImRoomParticipants> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(ImRoomParticipants::getRoomId, messageDto.getTargetId());
        List<ImRoomParticipants> imRoomParticipants = iImRoomParticipantsService.list(queryWrapper);
        if (CollectionUtils.isEmpty(imRoomParticipants)) {
            return;
        }

        // 给每个群成员发消息
        for (ImRoomParticipants imRoomParticipant : imRoomParticipants) {
            ImMessageParticipants imMessageParticipants = new ImMessageParticipants();
            imMessageParticipants.setMessageId(imMessages.getId());
            imMessageParticipants.setUserId(imRoomParticipant.getUserId());
            imMessageParticipants.setReadStatus(ReadStatus.UNREAD.code());

            iImMessageParticipantsService.save(imMessageParticipants);
        }
    }

    private ImMessages convertMessage(MessageDto messageDto) {
        ImMessages imMessages = new ImMessages();
        imMessages.setContent(messageDto.getContent());
        imMessages.setType(Integer.valueOf(messageDto.getMessageType()));

        imMessages.setTargetId(Long.valueOf(messageDto.getTargetId()));
        imMessages.setTargetType(messageDto.getTargetType());
        imMessages.setSenderUserId(Long.valueOf(messageDto.getSenderId()));
        imMessages.setReadStatus(ReadStatus.UNREAD.code());

        return imMessages;
    }
}
