package com.sqx.app.friend.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.complaint.db.domain.vo.ImFriendRequestsVo;
import com.sqx.app.friend.db.domain.bo.FriendAddBo;
import com.sqx.app.friend.db.domain.entity.ImFriends;
import com.sqx.app.friend.db.domain.vo.FriendInfoVO;
import com.sqx.app.friend.db.mapper.ImFriendsMapper;
import com.sqx.app.friend.db.service.IImFriendsService;
import com.sqx.app.friend.enums.FriendRequestsStatus;
import com.sqx.app.friend.service.FriendRequestService;
import com.sqx.common.core.domain.Result;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.core.exception.SqxException;
import com.sqx.common.mybatis.utils.PageUtil;
import com.sqx.app.friend.db.domain.entity.ImFriendRequests;
import com.sqx.app.friend.db.mapper.ImFriendRequestsMapper;
import com.sqx.app.friend.db.service.IImFriendRequestsService;
import com.sqx.common.shiro.utils.UserContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Objects;

/**
 * @author chengming
 * @since 2024/7/25
 */
@Service
public class FriendRequestServiceImpl implements FriendRequestService {
    @Resource
    private IImFriendRequestsService friendRequestsService;
    @Resource
    private IImFriendsService friendsService;
    @Resource
    private ImFriendRequestsMapper friendRequestsMapper;
    @Resource
    private ImFriendsMapper imFriendsMapper;

    @Override
    public Result add(FriendAddBo friendAddBo) {
        if (Objects.equals(friendAddBo.getFromUserId(), friendAddBo.getToUserId())) {
            throw new BizException("不能添加自己好友");
        }

        ImFriendRequests friendRequests = new ImFriendRequests();
        friendRequests.setSenderUserId(friendAddBo.getFromUserId());
        friendRequests.setReceiverUserId(friendAddBo.getToUserId());
        friendRequests.setMessage(friendAddBo.getMessage());
        friendRequests.setStatus(FriendRequestsStatus.WAIT.code());

        return Result.success(friendRequestsService.save(friendRequests));
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Result optFriendRequest(Long friendRequestId, Integer status) {
        ImFriendRequests friendRequests = friendRequestsService.getById(friendRequestId);
        if (Objects.isNull(friendRequestId)) {
            throw new SqxException("好友请求不存在");
        }

        friendRequests.setStatus(status);
        friendRequestsService.updateById(friendRequests);

        if (2 == status) {
            return Result.success();
        }

        // 添加双向好友
        ImFriends friends = buildSaveFriendEntity(friendRequests.getSenderUserId(), friendRequests.getReceiverUserId());
        friendsService.save(friends);
        ImFriends friendEntity = buildSaveFriendEntity(friendRequests.getReceiverUserId(), friendRequests.getSenderUserId());
        friendsService.save(friendEntity);

        return Result.success();
    }

    @Override
    public Result list(Long page, Long limit, Long userId) {
        Page<ImFriendRequests> initPage = PageUtil.initPage(page, limit);

        IPage<ImFriendRequestsVo> voIPage = friendRequestsMapper.page(initPage, userId);
        return Result.success(voIPage);
    }

    private ImFriends buildSaveFriendEntity(Long senderUserId, Long receiverUserId) {
        ImFriends friends = new ImFriends();
        friends.setUserIdFrom(senderUserId);
        friends.setUserIdTo(receiverUserId);

        return friends;
    }
}
