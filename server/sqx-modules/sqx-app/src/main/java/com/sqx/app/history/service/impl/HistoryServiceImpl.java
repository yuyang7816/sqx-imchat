package com.sqx.app.history.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.group.db.domain.entity.ImChatRooms;
import com.sqx.app.group.db.mapper.ImChatRoomsMapper;
import com.sqx.app.history.db.domain.bo.*;
import com.sqx.app.history.db.domain.entity.ImMessageParticipants;
import com.sqx.app.history.db.domain.entity.ImMessages;
import com.sqx.app.history.db.domain.vo.*;
import com.sqx.app.history.db.mapper.ImMessageParticipantsMapper;
import com.sqx.app.history.db.mapper.ImMessagesMapper;
import com.sqx.app.history.db.service.IImMessageParticipantsService;
import com.sqx.app.history.db.service.IImMessagesService;
import com.sqx.app.history.enums.MessageTargetType;
import com.sqx.app.history.enums.ReadStatus;
import com.sqx.app.history.service.HistoryService;
import com.sqx.common.core.domain.Result;
import com.sqx.common.mybatis.utils.PageUtil;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author chengming
 * @since 2024/7/26
 */
@Service
public class HistoryServiceImpl implements HistoryService {
    @Resource
    private ImMessagesMapper messagesMapper;
    @Resource
    private IImMessageParticipantsService iImMessageParticipantsService;
    @Resource
    private ImMessageParticipantsMapper messageParticipantsMapper;
    @Resource
    private ImChatRoomsMapper imChatRoomsMapper;
    @Resource
    private IImMessagesService iImMessagesService;

    @Override
    public Result getChatHistoryList(Long page, Long limit, Long userId, Long targetId, Integer type) {
        Page<ImMessages> initPage = PageUtil.initPage(page, limit);

        IPage<ImMessages> messagesIPage = null;
        // 查找用户聊天记录
        if (1 == type) {
            messagesIPage = messagesMapper.getUserChatHistoryList(initPage, userId, targetId);
        }

        // 查找群组聊天记录
        if (2 == type) {
//            messagesIPage = messagesMapper.getGroupChatHistoryList(initPage, userId, targetId);
        }

        return Result.success(messagesIPage);
    }

    @Override
    public Result getUnreadHistoryList(Long userId) {
        List<UnreadHistoryListVo> voList = new ArrayList<>();

        List<ImMessagesDto> messagesList = messagesMapper.getUnreadHistoryList(userId);
        if (CollectionUtils.isNotEmpty(messagesList)) {
            Map<Long, List<ImMessagesDto>> messagesMap = messagesList.stream().collect(Collectors.groupingBy(ImMessagesDto::getSenderUserId));
            messagesMap.forEach((senderUserId, messageList) -> {
                UnreadHistoryListVo vo = new UnreadHistoryListVo();
                vo.setSenderUserId(senderUserId);

                // 查询用户信息
                vo.setSenderUserName(messageList.get(0).getSenderUserName());
                vo.setSenderUserAvatar(messageList.get(0).getSenderUserAvatar());
                vo.setMessagesList(messagesList);

                voList.add(vo);
            });
        }

        return Result.success(voList);
    }

    @Override
    public Result updateMessageStatus(Long userId, MessageStatusUpdateBo messageStatusUpdateBo) {
        UpdateWrapper<ImMessageParticipants> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda()
                .eq(ImMessageParticipants::getUserId, userId)
                .in(ImMessageParticipants::getMessageId, messageStatusUpdateBo.getMessageIdList())
                .set(ImMessageParticipants::getReadStatus, ReadStatus.READ.code());

        return Result.success(iImMessageParticipantsService.update(new ImMessageParticipants(), updateWrapper));
    }

    @Override
    public Result clear(HistoryClearBo historyClearBo) {
        if (Objects.equals(historyClearBo.getType(), MessageTargetType.USER.code())) {
            clearUserHistory(historyClearBo.getUserId(), historyClearBo.getTargetId());
        }

        if (Objects.equals(historyClearBo.getType(), MessageTargetType.GROUP.code())) {
            clearGroupHistory(historyClearBo.getUserId(), historyClearBo.getTargetId());
        }

        return Result.success();
    }

    @Override
    public Result<?> delete(Long id) {
        messagesMapper.deleteById(id);
        iImMessageParticipantsService.remove(new QueryWrapper<ImMessageParticipants>()
                .lambda()
                .eq(ImMessageParticipants::getMessageId, id)
        );

        return Result.success();
    }

    @Override
    public Result<?> page(HistoryPageBo historyPageBo) {
        Page<ImMessages> initPage = PageUtil.initPage(historyPageBo.getPage(), historyPageBo.getLimit());

        if (Objects.equals(historyPageBo.getTargetType(), MessageTargetType.USER.code())) {
            // 用户消息
            IPage<MessagesVo> messagesVoIPage = messagesMapper.pageInfo(initPage, historyPageBo);
            if (CollectionUtils.isEmpty(messagesVoIPage.getRecords())) {
                return Result.success(Collections.emptyList());
            }

            // 修改消息为已读
            for (MessagesVo messagesVo : messagesVoIPage.getRecords()) {
                UpdateWrapper<ImMessages> updateWrapper = new UpdateWrapper<>();
                updateWrapper.lambda()
                        .eq(ImMessages::getId, messagesVo.getId())
                        .eq(ImMessages::getTargetId, historyPageBo.getUserId()) // 只修改自己的消息为已读
                        .set(ImMessages::getReadStatus, ReadStatus.READ.code());
                iImMessagesService.update(new ImMessages(), updateWrapper);
            }

            return Result.success(messagesVoIPage);
        } else {
            // 群组消息
            IPage<MessagesVo> groupChatHistoryList = messagesMapper.getGroupChatHistoryList(initPage, historyPageBo.getUserId(), historyPageBo.getTargetId(), historyPageBo.getContent());

            // 修改群消息为已读
            for (MessagesVo messagesVo : groupChatHistoryList.getRecords()) {
                messageParticipantsMapper.updateGroupReadStatus(historyPageBo.getUserId(), messagesVo.getTargetId());
            }

            return Result.success(groupChatHistoryList);
        }
    }

    @Override
    public IndexHistoryVo indexHistoryList(Long userId) {
        // 用户消息
        List<IndexHistoryListVo> voList = messagesMapper.indexHistoryList(userId);
        for (IndexHistoryListVo indexHistoryListVo : voList) {

            // 查询对方的用户信息
            Long opUserId = indexHistoryListVo.getSenderUserId();
            if (!Objects.equals(userId, indexHistoryListVo.getTargetId())) {
                opUserId = indexHistoryListVo.getTargetId();
            }

            OpUserInfoDto opUserInfoDto = messagesMapper.getOpUserInfo(userId, opUserId);

            // 查询和对方的未读消息数
            long count = countUserUnreadNum(userId, opUserId);
            indexHistoryListVo.setUnreadNum(count);
            indexHistoryListVo.setAvatar(opUserInfoDto.getAvatar());
            indexHistoryListVo.setUserName(opUserInfoDto.getUserName());
            indexHistoryListVo.setRemark(opUserInfoDto.getRemark());
        }

        /*
         * 群组消息
         * 1. 用户所有的群组
         * 2. 群组最后一条消息
         * 3. 群组信息
         */
        List<Long> chatRoomsIds = imChatRoomsMapper.findUserChatRoomsIds(userId);
        List<ImMessages> imMessagesList = messageParticipantsMapper.findUserChatRoomMessage(userId, chatRoomsIds);

        Map<Long, Optional<ImMessages>> maxImMessageMap = imMessagesList.stream().collect(Collectors.groupingBy(
                ImMessages::getTargetId,
                Collectors.reducing((m1, m2) -> m1.getCreateTime().isAfter(m2.getCreateTime()) ? m1 : m2))
        );

        List<ImMessages> chatRoomImMessageList = maxImMessageMap.values().stream()
                .filter(Optional::isPresent)
                .map(Optional::get)
                .collect(Collectors.toList());

        List<IndexHistoryListVo> chatRoomIndexHistoryListVoList = new ArrayList<>();
        for (ImMessages imMessages : chatRoomImMessageList) {
            IndexHistoryListVo vo = new IndexHistoryListVo();
            BeanUtils.copyProperties(imMessages, vo);

            // 查询群组信息
            QueryWrapper<ImChatRooms> queryWrapper = new QueryWrapper<>();
            queryWrapper.lambda().eq(ImChatRooms::getId, imMessages.getTargetId());
            ImChatRooms imChatRooms = imChatRoomsMapper.selectOne(queryWrapper);
            if (Objects.isNull(imChatRooms)) {
                continue;
            }

            // 九位群成员头像
            List<String> avatarList = imChatRoomsMapper.findUserAvatarList(imChatRooms.getId());
            vo.setAvatarList(avatarList);

            // 群组未读消息数
            Long groupUnreadNum = messageParticipantsMapper.countGroupUnreadNum(userId, imChatRooms.getId());

            vo.setUnreadNum(groupUnreadNum);
            vo.setGroupName(imChatRooms.getName());
            chatRoomIndexHistoryListVoList.add(vo);
        }

        voList.addAll(chatRoomIndexHistoryListVoList);

        Long allUnreadNum = 0L;
        for (IndexHistoryListVo vo : voList) {
            allUnreadNum += vo.getUnreadNum();
        }

        IndexHistoryVo vo = new IndexHistoryVo();
        vo.setVoList(voList);
        vo.setAllUnreadNum(allUnreadNum);
        return vo;
    }

    @Override
    public Result<IPage<MessagesVo>> groupHistory(GroupHistoryBo groupHistoryBo) {
        Page<ImMessages> initPage = PageUtil.initPage(groupHistoryBo.getPage(), groupHistoryBo.getLimit());

        IPage<MessagesVo> voIPage = messagesMapper.groupHistory(initPage, groupHistoryBo);

        return Result.success(voIPage);
    }

    @Override
    public Result<IPage<MessagesVo>> userHistory(UserHistoryBo userHistoryBo) {
        Page<Object> initPage = PageUtil.initPage(userHistoryBo.getPage(), userHistoryBo.getLimit());
        IPage<MessagesVo> voIPage = messagesMapper.userHistory(initPage, userHistoryBo);

        return Result.success(voIPage);
    }

    @Override
    public IPage<ChatHistoryVo> chatHistory(ChatHistoryBo chatHistoryBo) {
        Page<ImMessages> initPage = PageUtil.initPage(chatHistoryBo.getPage(), chatHistoryBo.getLimit());
        IPage<ChatHistoryVo> voIPage = messagesMapper.chatHistory(initPage, chatHistoryBo);

        return voIPage;
    }

    @Override
    public IPage<MessagesVo> userChatHistory(UserChatHistoryBo userChatHistoryBo) {
        Page<ImMessages> initPage = PageUtil.initPage(userChatHistoryBo.getPage(), userChatHistoryBo.getLimit());
        IPage<MessagesVo> voIPage = messagesMapper.userChatHistory(initPage, userChatHistoryBo);

        return voIPage;
    }

    private long countUserUnreadNum(Long userId, Long opUserId) {
        QueryWrapper<ImMessages> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(ImMessages::getReadStatus, ReadStatus.UNREAD.code())
                .eq(ImMessages::getSenderUserId, opUserId)
                .eq(ImMessages::getTargetType, MessageTargetType.USER.code())
                .eq(ImMessages::getTargetId, userId);

        return iImMessagesService.count(queryWrapper);
    }

    private void clearGroupHistory(Long userId, Long targetId) {
        QueryWrapper<ImMessages> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(ImMessages::getTargetType, 2)
                .eq(ImMessages::getTargetId, targetId);
        List<ImMessages> imMessages = iImMessagesService.list(queryWrapper);

        List<Long> messageIds = imMessages.stream().map(ImMessages::getId).collect(Collectors.toList());

        if (CollectionUtils.isNotEmpty(messageIds)) {
            LambdaQueryWrapper<ImMessageParticipants> lambdaQueryWrapper = new LambdaQueryWrapper<>();
            lambdaQueryWrapper
                    .eq(ImMessageParticipants::getUserId, userId)
                    .in(ImMessageParticipants::getMessageId, imMessages);

            iImMessageParticipantsService.remove(lambdaQueryWrapper);
        }
    }

    private void clearUserHistory(Long userId, Long targetId) {
        // 自己发送的消息
        QueryWrapper<ImMessages> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(ImMessages::getSenderUserId, userId)
                .eq(ImMessages::getTargetId, targetId)
                .eq(ImMessages::getTargetType, 1);

        List<ImMessages> imMessages = iImMessagesService.list(queryWrapper);
        List<Long> messageIds = imMessages.stream()
                .map(ImMessages::getId)
                .collect(Collectors.toList());
        if (CollectionUtils.isNotEmpty(messageIds)) {
            QueryWrapper<ImMessageParticipants> messageParticipantsQueryWrapper = new QueryWrapper<>();
            messageParticipantsQueryWrapper.lambda()
                    .in(ImMessageParticipants::getMessageId, messageIds);

            iImMessageParticipantsService.remove(messageParticipantsQueryWrapper);
        }
        iImMessagesService.remove(queryWrapper);

        // 好友发送的消息
        QueryWrapper<ImMessages> messagesQueryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(ImMessages::getSenderUserId, targetId)
                .eq(ImMessages::getTargetId, userId)
                .eq(ImMessages::getTargetType, 1);
        List<ImMessages> imMessagesList = iImMessagesService.list(messagesQueryWrapper);
        List<Long> messageIdList = imMessagesList.stream()
                .map(ImMessages::getId)
                .collect(Collectors.toList());
        if (CollectionUtils.isNotEmpty(messageIdList)) {
            QueryWrapper<ImMessageParticipants> messageParticipantsQueryWrapper = new QueryWrapper<>();
            messageParticipantsQueryWrapper.lambda()
                    .in(ImMessageParticipants::getMessageId, messageIdList);

            iImMessageParticipantsService.remove(messageParticipantsQueryWrapper);
        }
        iImMessagesService.remove(messagesQueryWrapper);
    }
}
