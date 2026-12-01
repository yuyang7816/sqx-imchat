package com.sqx.app.friend.db.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.complaint.db.domain.vo.ImFriendRequestsVo;
import com.sqx.app.friend.db.domain.entity.ImFriendRequests;
import org.apache.ibatis.annotations.Param;

/**
* @author Administrator
* @description 针对表【im_friend_requests(好友关系请求表)】的数据库操作Mapper
* @createDate 2024-07-25 16:07:33
* @Entity com.sqx.domain.repository.entity.im.ImFriendRequests
*/
public interface ImFriendRequestsMapper extends BaseMapper<ImFriendRequests> {

    IPage<ImFriendRequestsVo> page(Page<ImFriendRequests> initPage, @Param("userId") Long userId);

    Long getFriendNum(@Param("userId") Long userId);
}




