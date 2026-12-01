package com.sqx.app.friend.service.impl;

import cn.hutool.extra.pinyin.PinyinUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.friend.db.domain.bo.FriendSearchBo;
import com.sqx.app.friend.db.domain.bo.GroupFriendListBo;
import com.sqx.app.friend.db.domain.bo.IndexSearchBo;
import com.sqx.app.friend.db.domain.bo.UpdateRemarkBo;
import com.sqx.app.friend.db.domain.vo.FriendInfoVO;
import com.sqx.app.friend.db.domain.vo.FriendListVo;
import com.sqx.app.friend.db.domain.vo.GroupFriendVo;
import com.sqx.app.friend.db.domain.vo.IndexSearchVo;
import com.sqx.app.friend.db.mapper.ImFriendsMapper;
import com.sqx.app.friend.service.FriendService;
import com.sqx.app.group.db.domain.entity.ImChatRooms;
import com.sqx.app.group.db.domain.entity.ImRoomParticipants;
import com.sqx.app.group.db.domain.vo.ImChatRoomsVo;
import com.sqx.app.group.db.mapper.ImChatRoomsMapper;
import com.sqx.app.group.db.mapper.ImRoomParticipantsMapper;
import com.sqx.app.group.db.service.IImChatRoomsService;
import com.sqx.app.group.db.service.IImRoomParticipantsService;
import com.sqx.app.history.db.domain.entity.ImMessageParticipants;
import com.sqx.app.history.db.domain.entity.ImMessages;
import com.sqx.app.history.db.domain.vo.ImMessageVo;
import com.sqx.app.history.db.mapper.ImMessagesMapper;
import com.sqx.app.history.db.service.IImMessageParticipantsService;
import com.sqx.common.core.domain.Result;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.core.exception.SqxException;
import com.sqx.common.mybatis.utils.PageUtil;
import com.sqx.app.friend.db.domain.entity.ImFriends;
import com.sqx.common.shiro.utils.UserContextHolder;
import com.sqx.domain.db.entity.UserEntity;
import com.sqx.app.friend.db.service.IImFriendsService;
import com.sqx.domain.db.service.IUserService;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author chengming
 * @since 2024/7/24
 */
@Service
public class FriendServiceImpl implements FriendService {
    @Resource
    private ImFriendsMapper friendsMapper;
    @Resource
    private IImFriendsService iImFriendsService;
    @Resource
    private IUserService iUserService;
    @Resource
    private IImChatRoomsService imChatRoomsService;
    @Resource
    private ImChatRoomsMapper imChatRoomsMapper;
    @Resource
    private ImMessagesMapper imMessagesMapper;
    @Resource
    private ImRoomParticipantsMapper imRoomParticipantsMapper;
    @Resource
    private IImMessageParticipantsService imMessageParticipantsService;

    @Override
    public Result<IPage<UserEntity>> friendPage(Long page, Long limit, Long userId) {
        Page<UserEntity> initPage = PageUtil.initPage(page, limit);
        return Result.success(friendsMapper.friendPage(initPage, userId));
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Result delete(Long userId, Long deleteUserId) {
        iImFriendsService.remove(new QueryWrapper<ImFriends>()
                .lambda()
                .eq(ImFriends::getUserIdFrom, userId)
                .eq(ImFriends::getUserIdTo, deleteUserId)
        );

        iImFriendsService.remove(new QueryWrapper<ImFriends>()
                .lambda()
                .eq(ImFriends::getUserIdTo, userId)
                .eq(ImFriends::getUserIdFrom, deleteUserId)
        );

        // 删除好友聊天记录
        FriendServiceImpl currentProxy = (FriendServiceImpl) AopContext.currentProxy();
        currentProxy.removeChat(userId, deleteUserId);

        return Result.success();
    }

    @Transactional(rollbackFor = Exception.class)
    public void removeChat(Long userId, Long deleteUserId) {
        // 自己发送的消息
        QueryWrapper<ImMessages> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(ImMessages::getSenderUserId, userId)
                .eq(ImMessages::getTargetId, deleteUserId)
                .eq(ImMessages::getTargetType, 1);

        List<ImMessages> imMessages = imMessagesMapper.selectList(queryWrapper);
        List<Long> messageIds = imMessages.stream()
                .map(ImMessages::getId)
                .collect(Collectors.toList());
        if (CollectionUtils.isNotEmpty(messageIds)) {
            QueryWrapper<ImMessageParticipants> messageParticipantsQueryWrapper = new QueryWrapper<>();
            messageParticipantsQueryWrapper.lambda()
                    .in(ImMessageParticipants::getMessageId, messageIds);

            imMessageParticipantsService.remove(messageParticipantsQueryWrapper);
        }
        imMessagesMapper.delete(queryWrapper);

        // 好友发送的消息
        QueryWrapper<ImMessages> messagesQueryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(ImMessages::getSenderUserId, deleteUserId)
                .eq(ImMessages::getTargetId, userId)
                .eq(ImMessages::getTargetType, 1);
        List<ImMessages> imMessagesList = imMessagesMapper.selectList(messagesQueryWrapper);
        List<Long> messageIdList = imMessagesList.stream()
                .map(ImMessages::getId)
                .collect(Collectors.toList());
        if (CollectionUtils.isNotEmpty(messageIdList)) {
            QueryWrapper<ImMessageParticipants> messageParticipantsQueryWrapper = new QueryWrapper<>();
            messageParticipantsQueryWrapper.lambda()
                    .in(ImMessageParticipants::getMessageId, messageIdList);

            imMessageParticipantsService.remove(messageParticipantsQueryWrapper);
        }
        imMessagesMapper.delete(messagesQueryWrapper);
    }

    @Override
    public Result info(Long userId) {
        UserEntity userEntity = iUserService.getById(userId);
        if (Objects.isNull(userEntity)) {
            throw new SqxException("用户不存在");
        }

        // 查询好友备注
        Long appUserId = UserContextHolder.getAppUserId();
        QueryWrapper<ImFriends> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(ImFriends::getUserIdFrom, appUserId)
                .eq(ImFriends::getUserIdTo, userId);
        ImFriends imFriends = iImFriendsService.getOne(queryWrapper);
        if (Objects.isNull(imFriends)) {
            throw new BizException("对方当前不是您的好友");
        }

        userEntity.setRemark(imFriends.getRemark());
        return Result.success(userEntity);
    }

    @Override
    public FriendListVo friendList(Long userId, String firstLetter) {
        List<UserEntity> userEntityList = friendsMapper.friendList(userId);

        Map<String, List<UserEntity>> userMap = groupByUserNameFirstLetter(userEntityList);

        List<FriendListVo.FriendVO> friendList = userMap.entrySet().stream()
                .map(entry -> {
                    FriendListVo.FriendVO friendListVo = new FriendListVo.FriendVO();
                    friendListVo.setFirstLetter(entry.getKey());
                    friendListVo.setUserEntityList(entry.getValue());
                    return friendListVo;
                })
                .sorted((a, b) -> {
                    if ("#".equals(a.getFirstLetter())) {
                        return 1;
                    } else if ("#".equals(b.getFirstLetter())) {
                        return -1;
                    } else {
                        return a.getFirstLetter().compareTo(b.getFirstLetter());
                    }
                }) // 按首字母排序
                .collect(Collectors.toList());

        int friendSize = 0;
        for (FriendListVo.FriendVO friendVO : friendList) {
            friendSize += friendVO.getUserEntityList().size();
        }

        FriendListVo friendListVo = new FriendListVo();
        friendListVo.setFriendList(friendList);
        friendListVo.setFriendSize(friendSize);
        return friendListVo;
    }

    @Override
    public List<UserEntity> search(FriendSearchBo friendSearchBo) {
        List<UserEntity> userEntityList = friendsMapper.search(friendSearchBo);
        return userEntityList;
    }

    @Override
    public void updateRemark(UpdateRemarkBo updateRemarkBo) {
        QueryWrapper<ImFriends> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(ImFriends::getUserIdFrom, updateRemarkBo.getCurrUserId())
                .eq(ImFriends::getUserIdTo, updateRemarkBo.getUserId());

        boolean exists = iImFriendsService.exists(queryWrapper);
        if (!exists) {
            throw new BizException("对方当前不是您的好友");
        }

        UpdateWrapper<ImFriends> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda()
                .eq(ImFriends::getUserIdFrom, updateRemarkBo.getCurrUserId())
                .eq(ImFriends::getUserIdTo, updateRemarkBo.getUserId())
                .set(ImFriends::getRemark, updateRemarkBo.getRemark());

        iImFriendsService.update(new ImFriends(), updateWrapper);
    }

    @Override
    public IndexSearchVo indexSearch(IndexSearchBo indexSearchBo) {
        // 搜索好友
        List<UserEntity> userEntityList = friendsMapper.indexSearch(indexSearchBo.getUserId(), indexSearchBo.getQuery());
        userEntityList = userEntityList.stream()
                .filter(item -> !Objects.equals(item.getUserId(), indexSearchBo.getUserId()))
                .collect(Collectors.toList());

        // 搜索群组
        List<ImChatRoomsVo> imChatRoomsVoList = searchChatRooms(indexSearchBo);

        // 搜索用户聊天记录
        List<ImMessageVo> messageVoList = getMessageVoList(indexSearchBo);

        IndexSearchVo vo = new IndexSearchVo();
        vo.setUserEntityList(userEntityList);
        vo.setImChatRoomsVoList(imChatRoomsVoList);
        vo.setMessageList(messageVoList);
        return vo;
    }

    @Override
    public List<GroupFriendVo> groupFriendList(GroupFriendListBo groupFriendListBo) {
        List<GroupFriendVo> voList = new ArrayList<>();

        // 好友列表
        List<UserEntity> userEntityList = friendsMapper.friendListWithSearchKey(groupFriendListBo.getUserId(), groupFriendListBo.getSearchKey());

        // 群组成员userId
        List<Long> roomParticipantsMapperUserIdList = imRoomParticipantsMapper.getUserIdList(groupFriendListBo.getGroupId());

        // 判断好友是否已经在群组里
        for (UserEntity userEntity : userEntityList) {
            boolean flag = roomParticipantsMapperUserIdList.contains(userEntity.getUserId());

            String friendRemark = getFriendRemark(groupFriendListBo.getUserId(), userEntity.getUserId());
            GroupFriendVo vo = new GroupFriendVo();
            FriendInfoVO friendInfoVO = new FriendInfoVO();
            BeanUtils.copyProperties(userEntity, friendInfoVO);
            friendInfoVO.setRemark(friendRemark);

            vo.setFriendInfo(friendInfoVO);
            vo.setFlag(flag);

            voList.add(vo);
        }

        return voList;
    }

    private List<Long> getFriendList(Long userId, String searchKey) {
        QueryWrapper<ImFriends> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(ImFriends::getUserIdFrom, userId)
                .like(ImFriends::getRemark, searchKey);

        List<ImFriends> friendsList = iImFriendsService.list(queryWrapper);
        List<Long> friendsIdList = friendsList.stream().map(ImFriends::getUserIdTo).collect(Collectors.toList());
        return friendsIdList;
    }

    /*
       搜索聊天记录
       1. 搜索用户聊天记录
       2. 搜索群组聊天记录
    */
    private List<ImMessageVo> getMessageVoList(IndexSearchBo indexSearchBo) {
        List<ImMessageVo> messageVoList = imMessagesMapper.searchUserMessage(indexSearchBo.getUserId(), indexSearchBo.getQuery());
        for (ImMessageVo imMessageVo : messageVoList) {
            if (Objects.equals(imMessageVo.getSenderUserId(), indexSearchBo.getUserId())) {
                // 自己发的消息，查target_id的信息
                UserEntity userEntity = iUserService.getById(imMessageVo.getTargetId());

                // 好友备注
                String remark = getFriendRemark(indexSearchBo.getUserId(), imMessageVo.getTargetId());

                imMessageVo.setRemark(remark);
                imMessageVo.setAvatar(userEntity.getAvatar());
                imMessageVo.setUserName(userEntity.getUserName());
            } else {
                // 别人发的消息，查senderUserId的信息
                UserEntity userEntity = iUserService.getById(imMessageVo.getSenderUserId());

                // 好友备注
                String remark = getFriendRemark(indexSearchBo.getUserId(), imMessageVo.getSenderUserId());

                imMessageVo.setRemark(remark);
                imMessageVo.setAvatar(userEntity.getAvatar());
                imMessageVo.setUserName(userEntity.getUserName());
            }
        }

        // 搜索群组消息
        List<ImMessageVo> groupMessageVoList = imMessagesMapper.searchUserGroupMessage(indexSearchBo.getUserId(), indexSearchBo.getQuery());
        for (ImMessageVo imMessageVo : groupMessageVoList) {
            ImChatRooms imChatRooms = imChatRoomsService.getById(imMessageVo.getTargetId());

            List<String> userAvatarList = imChatRoomsMapper.findUserAvatarList(imMessageVo.getTargetId());

            imMessageVo.setGroupName(imChatRooms.getName());
            imMessageVo.setAvatarList(userAvatarList);
        }

        messageVoList.addAll(groupMessageVoList);
        return messageVoList;
    }

    private String getFriendRemark(Long userId, Long targetId) {
        QueryWrapper<ImFriends> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(ImFriends::getUserIdFrom, userId)
                .eq(ImFriends::getUserIdTo, targetId);

        ImFriends imFriends = iImFriendsService.getOne(queryWrapper);

        return StringUtils.isBlank(imFriends.getRemark()) ? "" : imFriends.getRemark();
    }

    // 搜索群组
    private List<ImChatRoomsVo> searchChatRooms(IndexSearchBo indexSearchBo) {
//        QueryWrapper<ImChatRooms> queryWrapper = new QueryWrapper<>();
//        queryWrapper.lambda()
//                .eq(ImChatRooms::getOwnerUserId, indexSearchBo.getUserId())
//                .like(ImChatRooms::getName, indexSearchBo.getQuery());
//        List<ImChatRooms> imChatRoomsList = imChatRoomsService.list(queryWrapper);
//
//        List<ImChatRoomsVo> imChatRoomsVoList = new ArrayList<>();
//        for (ImChatRooms imChatRooms : imChatRoomsList) {
//            ImChatRoomsVo imChatRoomsVo = new ImChatRoomsVo();
//            BeanUtils.copyProperties(imChatRooms, imChatRoomsVo);
//
//            List<String> userAvatarList = imChatRoomsMapper.findUserAvatarList(imChatRooms.getId());
//            imChatRoomsVo.setAvatarList(userAvatarList);
//
//            imChatRoomsVoList.add(imChatRoomsVo);
//        }

        List<ImChatRoomsVo> myGroupList = imRoomParticipantsMapper.getMyGroupList(indexSearchBo.getUserId(), indexSearchBo.getQuery());
//        imChatRoomsVoList.addAll(myGroupList);
        return myGroupList;
    }

    private Map<String, List<UserEntity>> groupByUserNameFirstLetter(List<UserEntity> userEntityList) {
        Map<String, List<UserEntity>> userMap = initUserMap();

        for (UserEntity userEntity : userEntityList) {
            String pinyin = PinyinUtil.getPinyin(userEntity.getUserName()).toUpperCase();
            String firstLetter = String.valueOf(pinyin.charAt(0));

            if (StringUtils.isBlank(firstLetter) || !userMap.containsKey(firstLetter)) {
                firstLetter = "#";
            }

            userMap.get(firstLetter).add(userEntity);
        }

        return userMap;
    }

    private Map<String, List<UserEntity>> initUserMap() {
        Map<String, List<UserEntity>> userMap = new HashMap<>();

        for (char c = 'A'; c <= 'Z'; c++) {
            userMap.put(String.valueOf(c), new ArrayList<>());
        }

        userMap.put("#", new ArrayList<>());
        return userMap;
    }
}
