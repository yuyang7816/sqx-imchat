package com.sqx.app.friend.db.service.impl;


import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.app.friend.db.domain.entity.ImFriends;
import com.sqx.app.friend.db.mapper.ImFriendsMapper;
import com.sqx.app.friend.db.service.IImFriendsService;
import org.springframework.stereotype.Service;

/**
* @author Administrator
* @description 针对表【im_friends(好友关系表)】的数据库操作Service实现
* @createDate 2024-07-25 15:57:15
*/
@Service
public class IImFriendsServiceImpl extends ServiceImpl<ImFriendsMapper, ImFriends>
    implements IImFriendsService {

}




