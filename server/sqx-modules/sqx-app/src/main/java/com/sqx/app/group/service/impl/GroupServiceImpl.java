package com.sqx.app.group.service.impl;

import cn.hutool.extra.qrcode.QrCodeUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.group.db.domain.bo.*;
import com.sqx.app.group.db.domain.vo.GroupRequestsListVo;
import com.sqx.app.group.db.domain.vo.GroupUserListVo;
import com.sqx.app.group.db.domain.vo.ImChatRoomsVo;
import com.sqx.app.group.db.mapper.ImChatRoomsMapper;
import com.sqx.app.group.enums.GroupInviteVerify;
import com.sqx.app.group.enums.GroupRequestsStatus;
import com.sqx.app.group.enums.GroupStatus;
import com.sqx.app.group.service.GroupService;
import com.sqx.app.history.db.domain.entity.ImMessageParticipants;
import com.sqx.app.history.db.domain.entity.ImMessages;
import com.sqx.app.history.db.service.IImMessageParticipantsService;
import com.sqx.app.history.db.service.IImMessagesService;
import com.sqx.app.history.enums.ReadStatus;
import com.sqx.common.core.domain.Result;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.core.exception.SqxException;
import com.sqx.common.mybatis.utils.PageUtil;
import com.sqx.app.group.db.domain.entity.ImChatRooms;
import com.sqx.app.group.db.domain.entity.ImGroupRequests;
import com.sqx.app.group.db.domain.entity.ImRoomParticipants;
import com.sqx.domain.db.entity.UserEntity;
import com.sqx.app.group.db.mapper.ImRoomParticipantsMapper;
import com.sqx.app.group.db.service.IImChatRoomsService;
import com.sqx.app.group.db.service.IImGroupRequestsService;
import com.sqx.app.group.db.service.IImRoomParticipantsService;
import com.sqx.domain.db.service.IUserService;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.io.File;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author chengming
 * @since 2024/7/26
 */
@Service
public class GroupServiceImpl implements GroupService {
    @Resource
    private IImChatRoomsService iImChatRoomsService;
    @Resource
    private ImChatRoomsMapper chatRoomsMapper;
    @Resource
    private ImRoomParticipantsMapper roomParticipantsMapper;
    @Resource
    private IImRoomParticipantsService iImRoomParticipantsService;
    @Resource
    private IImGroupRequestsService iImGroupRequestsService;
    @Resource
    private IUserService userService;
    @Resource
    private IImMessagesService iImMessagesService;
    @Resource
    private IImMessageParticipantsService iImMessageParticipantsService;

    @Override
    public Result getMyGroupList(Long userId) {
        List<ImChatRoomsVo> chatRoomsList = roomParticipantsMapper.getMyGroupList(userId, null);

        for (ImChatRoomsVo vo : chatRoomsList) {
            List<String> userAvatarList = chatRoomsMapper.findUserAvatarList(vo.getId());
            vo.setAvatarList(userAvatarList);
        }

        return Result.success(chatRoomsList);
    }

    @Override
    public Result addGroup(GroupAddBo groupAddBo) {
        ImChatRooms chatRooms = iImChatRoomsService.getById(groupAddBo.getGroupId());
        if (Objects.isNull(chatRooms)) {
            throw new SqxException("群组不存在");
        }

        // 加入群组
        if (Objects.equals(chatRooms.getInviteVerify(), GroupInviteVerify.DISABLE.code())) {
            // 没有开启验证直接加入群组
            ImRoomParticipants roomParticipants = new ImRoomParticipants();
            roomParticipants.setRoomId(groupAddBo.getGroupId());
            roomParticipants.setUserId(groupAddBo.getUserId());

            iImRoomParticipantsService.save(roomParticipants);
        } else {
            ImGroupRequests groupRequests = new ImGroupRequests();
            groupRequests.setGroupId(groupAddBo.getGroupId());
            groupRequests.setUserId(groupAddBo.getUserId());
            groupRequests.setStatus(GroupRequestsStatus.WAIT.code());

            iImGroupRequestsService.save(groupRequests);
        }

        return Result.success();
    }

    @Override
    public Result leaveGroup(GroupLeaveBo groupLeaveBo) {
        if (checkGroupParticipantsExist(groupLeaveBo.getGroupId(), groupLeaveBo.getUserId())) {
            QueryWrapper<ImRoomParticipants> queryWrapper = new QueryWrapper<>();
            queryWrapper.lambda()
                    .eq(ImRoomParticipants::getRoomId, groupLeaveBo.getGroupId())
                    .eq(ImRoomParticipants::getUserId, groupLeaveBo.getUserId());

            iImRoomParticipantsService.remove(queryWrapper);
        }

        // 删除用户群组消息关联
        roomParticipantsMapper.deleteUserMessage(groupLeaveBo.getGroupId(), groupLeaveBo.getUserId());
        return Result.success();
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Result disbandGroup(GroupDisbandBo groupDisbandBo) {
        ImChatRooms chatRooms = iImChatRoomsService.getById(groupDisbandBo.getGroupId());
        if (Objects.isNull(chatRooms)) {
            throw new SqxException("群组不存在");
        }

        if (!Objects.equals(groupDisbandBo.getUserId(), chatRooms.getOwnerUserId())) {
            throw new SqxException("您不是管理员，不能解散群组");
        }

        // 移除群组下的组员关联关系
        QueryWrapper<ImRoomParticipants> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(ImRoomParticipants::getRoomId, groupDisbandBo.getGroupId());
        iImRoomParticipantsService.remove(queryWrapper);

        // 删除群组信息
        iImChatRoomsService.removeById(groupDisbandBo.getGroupId());

        // 删除群组验证信息
        QueryWrapper<ImGroupRequests> groupRequestsQueryWrapper = new QueryWrapper<>();
        groupRequestsQueryWrapper.lambda()
                .eq(ImGroupRequests::getGroupId, groupDisbandBo.getGroupId());
        iImGroupRequestsService.remove(groupRequestsQueryWrapper);

        // 删除所有群消息
        List<ImMessages> messagesList = iImMessagesService.list(new LambdaQueryWrapper<ImMessages>()
                .eq(ImMessages::getTargetType, 2)
                .eq(ImMessages::getTargetId, groupDisbandBo.getGroupId()));
        iImMessagesService.removeBatchByIds(messagesList);

        // 删除所有群关联消息
        if (CollectionUtils.isNotEmpty(messagesList)) {
            List<Long> messagesIdList = messagesList.stream().map(ImMessages::getId).collect(Collectors.toList());
            iImMessageParticipantsService.remove(new LambdaQueryWrapper<ImMessageParticipants>()
                    .in(ImMessageParticipants::getMessageId, messagesIdList)
            );
        }

        return Result.success();
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Result initGroup(GroupInitBo groupInitBo) {
        UserEntity userEntity = userService.getById(groupInitBo.getOwnerUserId());

        // 新增群组信息
        ImChatRooms chatRooms = new ImChatRooms();
        chatRooms.setOwnerUserId(userEntity.getUserId());
        chatRooms.setName(userEntity.getUserName() + "发起的群聊");
        // 默认开启群聊验证
        chatRooms.setInviteVerify(GroupInviteVerify.ENABLE.code());
        chatRooms.setStatus(GroupStatus.ENABLE.code());
        iImChatRoomsService.save(chatRooms);

        File file = new File("upload/group/" + chatRooms.getId() + ".jpg");
        QrCodeUtil.generate(String.valueOf(chatRooms.getId()), 200, 200, file);
        chatRooms.setQrCode(file.getPath());
        iImChatRoomsService.updateById(chatRooms);

        // 新增组员关联信息
        if (CollectionUtils.isNotEmpty(groupInitBo.getUserIdList())) {
            GroupServiceImpl currentProxy = (GroupServiceImpl) AopContext.currentProxy();
            currentProxy.addRoomParticipants(chatRooms.getId(), groupInitBo.getUserIdList(), groupInitBo.getOwnerUserId());
        }

        // 给群成员发消息
        ImMessages imMessages = new ImMessages();
        imMessages.setContent(userEntity.getUserName() + "发起了群聊");
        imMessages.setType(1);
        imMessages.setTargetType(2);
        imMessages.setSenderUserId(userEntity.getUserId());
        imMessages.setTargetId(chatRooms.getId());
        imMessages.setReadStatus(ReadStatus.UNREAD.code());

        iImMessagesService.save(imMessages);

        // 消息参与者
        for (Long userId : groupInitBo.getUserIdList()) {
            ImMessageParticipants imMessageParticipants = new ImMessageParticipants();
            imMessageParticipants.setUserId(userId);
            imMessageParticipants.setMessageId(imMessages.getId());
            imMessageParticipants.setReadStatus(ReadStatus.UNREAD.code());

            iImMessageParticipantsService.save(imMessageParticipants);
        }

        return Result.success();
    }

    @Transactional(rollbackFor = Exception.class)
    public void addRoomParticipants(Long groupId, List<Long> userIdList, Long ownerUserId) {
        List<ImRoomParticipants> roomParticipantsList = userIdList.stream().map(item -> {
            ImRoomParticipants roomParticipants = new ImRoomParticipants();
            roomParticipants.setRoomId(groupId);
            roomParticipants.setUserId(item);

            return roomParticipants;
        }).collect(Collectors.toList());

        // 群组管理员也是群组参与者
        if (Objects.nonNull(ownerUserId)) {
            ImRoomParticipants roomParticipants = new ImRoomParticipants();
            roomParticipants.setRoomId(groupId);
            roomParticipants.setUserId(ownerUserId);
            roomParticipantsList.add(roomParticipants);
        }

        iImRoomParticipantsService.saveBatch(roomParticipantsList);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Result inviteAddGroup(GroupInviteAddBo groupInviteAddBo) {
        GroupServiceImpl currentProxy = (GroupServiceImpl) AopContext.currentProxy();
        ImChatRooms chatRooms = iImChatRoomsService.getById(groupInviteAddBo.getGroupId());
        if (Objects.isNull(chatRooms)) {
            throw new SqxException("群组不存在");
        }

        if (CollectionUtils.isNotEmpty(groupInviteAddBo.getUserIdList())) {
            if (Objects.equals(groupInviteAddBo.getUserId(), chatRooms.getOwnerUserId()) || Objects.equals(chatRooms.getInviteVerify(), GroupInviteVerify.DISABLE.code())) {
                // 管理员可以直接邀请加入群组
                currentProxy.addRoomParticipants(groupInviteAddBo.getGroupId(), groupInviteAddBo.getUserIdList(), null);
            }

            if (Objects.equals(chatRooms.getInviteVerify(), GroupInviteVerify.ENABLE.code())) {
                currentProxy.addGroupRequests(groupInviteAddBo);
            }
        }

        return Result.success();
    }

    @Transactional(rollbackFor = Exception.class)
    public void addGroupRequests(GroupInviteAddBo groupInviteAddBo) {
        List<ImGroupRequests> imGroupRequestsList = new ArrayList<>();
        for (Long userId : groupInviteAddBo.getUserIdList()) {
            ImGroupRequests groupRequests = new ImGroupRequests();
            groupRequests.setGroupId(groupInviteAddBo.getGroupId());
            groupRequests.setInviterId(groupInviteAddBo.getUserId());
            groupRequests.setUserId(userId);
            groupRequests.setStatus(GroupRequestsStatus.WAIT.code());

            imGroupRequestsList.add(groupRequests);
        }

        iImGroupRequestsService.saveBatch(imGroupRequestsList);

    }

    @Override
    public Result update(GroupUpdateBo groupUpdateBo) {
        ImChatRooms chatRooms = iImChatRoomsService.getById(groupUpdateBo.getGroupId());
        if (Objects.isNull(chatRooms)) {
            throw new SqxException("群聊不存在");
        }

        if (Objects.nonNull(chatRooms.getOwnerUserId()) && !Objects.equals(chatRooms.getOwnerUserId(), groupUpdateBo.getUserId())) {
            throw new SqxException("你不是管理员，不能转让管理权");
        }

        UpdateWrapper<ImChatRooms> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda()
                .eq(ImChatRooms::getId, groupUpdateBo.getGroupId())
                .set(Objects.nonNull(groupUpdateBo.getOwnerUserId()), ImChatRooms::getOwnerUserId, groupUpdateBo.getOwnerUserId())
                .set(StringUtils.isNotBlank(groupUpdateBo.getGroupName()), ImChatRooms::getName, groupUpdateBo.getGroupName())
                .set(StringUtils.isNotBlank(groupUpdateBo.getQrCode()), ImChatRooms::getQrCode, groupUpdateBo.getQrCode())
                .set(Objects.nonNull(groupUpdateBo.getNotice()), ImChatRooms::getNotice, groupUpdateBo.getNotice())
                .set(Objects.nonNull(groupUpdateBo.getNoticeImg()), ImChatRooms::getNoticeImg, groupUpdateBo.getNoticeImg());

        return Result.success(iImChatRoomsService.update(new ImChatRooms(), updateWrapper));
    }

    @Override
    public Result updateGroupRequests(GroupRequestsUpdateBo groupRequestsUpdateBo) {
        // 群组验证信息
        ImGroupRequests groupRequests = iImGroupRequestsService.getById(groupRequestsUpdateBo.getGroupRequestsId());
        if (Objects.isNull(groupRequests)) {
            throw new SqxException("群聊验证信息不存在");
        }

        UpdateWrapper<ImGroupRequests> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda()
                .eq(ImGroupRequests::getId, groupRequestsUpdateBo.getGroupRequestsId())
                .set(ImGroupRequests::getHandlerId, groupRequestsUpdateBo.getUserId())
                .set(ImGroupRequests::getStatus, groupRequestsUpdateBo.getStatus())
                .set(StringUtils.isNotBlank(groupRequestsUpdateBo.getDescription()), ImGroupRequests::getDescription, groupRequestsUpdateBo.getDescription());

        // 如果通过添加用户到群组
        if (Objects.equals(GroupRequestsStatus.PASSED.code(), groupRequestsUpdateBo.getStatus())
                && !checkGroupParticipantsExist(groupRequests.getGroupId(), groupRequestsUpdateBo.getUserId())) {
            ImRoomParticipants roomParticipants = new ImRoomParticipants();
            roomParticipants.setUserId(groupRequestsUpdateBo.getUserId());
            roomParticipants.setRoomId(groupRequests.getGroupId());

            iImRoomParticipantsService.save(roomParticipants);
        }

        return Result.success(iImGroupRequestsService.update(new ImGroupRequests(), updateWrapper));
    }

    @Override
    public Result groupRequestsList(Long page, Long limit, Long groupId) {
        List<GroupRequestsListVo> voList = new ArrayList<>();
        Page<ImGroupRequests> initPage = PageUtil.initPage(page, limit);

        QueryWrapper<ImGroupRequests> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(ImGroupRequests::getGroupId, groupId);
        List<ImGroupRequests> groupRequestsList = iImGroupRequestsService.list(queryWrapper);
        if (CollectionUtils.isNotEmpty(groupRequestsList)) {
            for (ImGroupRequests groupRequests : groupRequestsList) {
                GroupRequestsListVo vo = new GroupRequestsListVo();
                BeanUtils.copyProperties(groupRequests, vo);

                UserEntity userEntity = getUserInfo(groupRequests.getUserId());
                vo.setUserName(userEntity.getUserName());
                vo.setUserAvatar(userEntity.getAvatar());

                UserEntity inviterInfo = getUserInfo(groupRequests.getInviterId());
                vo.setInviterName(inviterInfo.getUserName());
                vo.setInviterAvatar(inviterInfo.getAvatar());

                UserEntity handlerInfo = getUserInfo(groupRequests.getHandlerId());
                vo.setHandlerName(handlerInfo.getUserName());
                vo.setHandlerAvatar(handlerInfo.getAvatar());

                voList.add(vo);
            }
        }

        voList.sort(Comparator
                .comparing(GroupRequestsListVo::getStatus)
                .thenComparing(GroupRequestsListVo::getCreateTime).reversed()
        );

        return Result.success(voList);
    }

    @Override
    public Result changeGroupOwner(GroupChangeOwnerBo groupChangeOwnerBo) {
        // 查询群组信息
        ImChatRooms chatRooms = getGroupInfo(groupChangeOwnerBo.getGroupId());
        if (Objects.isNull(chatRooms)) {
            throw new SqxException("群组信息不存在");
        }
        if (!Objects.equals(chatRooms.getOwnerUserId(), groupChangeOwnerBo.getUserId())) {
            throw new SqxException("您不是群组管理员，无法执行此操作");
        }

        // 查询用户信息
        UserEntity userInfo = userService.getById(groupChangeOwnerBo.getTargetUserId());
        if(Objects.isNull(userInfo)) {
            throw new SqxException("目标用户信息不存在");
        }

        // 更新群组信息
        UpdateWrapper<ImChatRooms> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda()
                .eq(ImChatRooms::getId, groupChangeOwnerBo.getGroupId())
                .set(ImChatRooms::getOwnerUserId, groupChangeOwnerBo.getTargetUserId());

        iImChatRoomsService.update(new ImChatRooms(), updateWrapper);
        return Result.success();
    }

    @Override
    public Result<IPage<ImChatRoomsVo>> page(GroupPageBo groupPageBo) {
        Page<ImChatRooms> initPage = PageUtil.initPage(groupPageBo.getPage(), groupPageBo.getLimit());

        IPage<ImChatRooms> imChatRoomsIPage = chatRoomsMapper.pageInfo(initPage, groupPageBo);
        List<ImChatRoomsVo> voList = CollectionUtils.isNotEmpty(imChatRoomsIPage.getRecords()) ? imChatRoomsIPage.getRecords().stream().map(item -> {
            ImChatRoomsVo vo = new ImChatRoomsVo();
            BeanUtils.copyProperties(item, vo);

            UserEntity userEntity = userService.getById(item.getOwnerUserId());
            if (Objects.nonNull(userEntity)) {
                vo.setOwnerUserInfo(userEntity);
            }

            return vo;
        }).collect(Collectors.toList()) : Collections.emptyList();

        IPage<ImChatRoomsVo> iPage = PageUtil.copyPage(imChatRoomsIPage, voList);
        return Result.success(iPage);
    }

    @Override
    public Result<?> updateStatus(GroupUpdateStatusBo groupUpdateStatusBo) {
        UpdateWrapper<ImChatRooms> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda()
                .eq(ImChatRooms::getId, groupUpdateStatusBo.getId())
                .set(ImChatRooms::getStatus, groupUpdateStatusBo.getStatus());

        iImChatRoomsService.update(new ImChatRooms(), updateWrapper);
        return Result.success();
    }

    @Override
    public List<GroupUserListVo> groupUserList(GroupUserListBo groupUserListBo) {
        List<GroupUserListVo> groupUserList = roomParticipantsMapper.groupUserList(groupUserListBo);

        return groupUserList;
    }

    @Override
    public ImChatRooms info(Long groupId) {
        ImChatRooms imChatRooms = iImChatRoomsService.getById(groupId);
        if (Objects.isNull(imChatRooms)) {
            throw new BizException("群组信息不存在");
        }

        ImChatRoomsVo vo = new ImChatRoomsVo();
        BeanUtils.copyProperties(imChatRooms, vo);

        // 九位群成员头像
        List<String> avatarList = chatRoomsMapper.findUserAvatarList(imChatRooms.getId());
        vo.setAvatarList(avatarList);

        return vo;
    }

    @Override
    public void kickOutGroup(GroupKickOutBo groupKickOutBo) {
        // 删除群组关联信息
        QueryWrapper<ImRoomParticipants> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(ImRoomParticipants::getRoomId, groupKickOutBo.getGroupId())
                .eq(ImRoomParticipants::getUserId, groupKickOutBo.getTargetUserId());

        iImRoomParticipantsService.remove(queryWrapper);

        // 删除用户群组消息关联
        roomParticipantsMapper.deleteUserMessage(groupKickOutBo.getGroupId(), groupKickOutBo.getTargetUserId());
    }

    /**
     * 获取群组信息
     * @param groupId
     * @return
     */
    private ImChatRooms getGroupInfo(Long groupId) {
        QueryWrapper<ImChatRooms> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ImChatRooms::getId, groupId);

        return iImChatRoomsService.getOne(queryWrapper);
    }

    /**
     * 获取用户信息
     * @param userId
     * @return
     */
    private UserEntity getUserInfo(Long userId) {
        if (Objects.isNull(userId)) {
            return new UserEntity();
        }

        QueryWrapper<UserEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(UserEntity::getUserId, userId);

        UserEntity userEntity = userService.getOne(queryWrapper);
        if (Objects.isNull(userEntity)) {
            return new UserEntity();
        }

        return userEntity;
    }

    /**
     * 校验用户是否已加入群组
     * @param groupId
     * @param userId
     * @return
     */
    private boolean checkGroupParticipantsExist(Long groupId, Long userId) {
        QueryWrapper<ImRoomParticipants> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(ImRoomParticipants::getRoomId, groupId)
                .eq(ImRoomParticipants::getUserId, userId);

        return iImRoomParticipantsService.exists(queryWrapper);
    }

    /**
     * 校验群组是否存在
     * @param groupId
     * @return
     */
    private boolean checkGroupExist(Long groupId) {
        QueryWrapper<ImChatRooms> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ImChatRooms::getId, groupId);
        long count = iImChatRoomsService.count(queryWrapper);

        return 0 < count;
    }
}
