package com.sqx.app.friend.db.service.impl;


import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.app.friend.db.domain.entity.ImFriendRequests;
import com.sqx.app.friend.db.mapper.ImFriendRequestsMapper;
import com.sqx.app.friend.db.service.IImFriendRequestsService;
import org.springframework.stereotype.Service;

/**
* @author Administrator
* @description 针对表【im_friend_requests(好友关系请求表)】的数据库操作Service实现
* @createDate 2024-07-25 16:07:33
*/
@Service
public class IImFriendRequestsServiceImpl extends ServiceImpl<ImFriendRequestsMapper, ImFriendRequests>
    implements IImFriendRequestsService {

}




