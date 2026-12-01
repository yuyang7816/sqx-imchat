package com.sqx.app.friend.db.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.friend.db.domain.bo.FriendSearchBo;
import com.sqx.app.friend.db.domain.entity.ImFriends;
import com.sqx.app.friend.db.domain.vo.FriendInfoVO;
import com.sqx.domain.db.entity.UserEntity;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
* @author Administrator
* @description 针对表【im_friends(好友关系表)】的数据库操作Mapper
* @createDate 2024-07-25 15:57:15
* @Entity com.sqx.domain.repository.entity.im.ImFriends
*/
public interface ImFriendsMapper extends BaseMapper<ImFriends> {

    IPage<UserEntity> friendPage(Page<UserEntity> initPage, @Param("userId") Long userId);

    List<UserEntity> friendList(@Param("userId") Long userId);

    List<UserEntity> search(@Param("param") FriendSearchBo friendSearchBo);

    FriendInfoVO friendInfo(@Param("userId")Long userId, @Param("friendUserId") Long friendUserId);

    List<UserEntity> indexSearch(@Param("userId") Long userId, @Param("query") String query);

    List<String> getRemarkList(@Param("userId") Long userId);

    List<UserEntity> friendListWithSearchKey(@Param("userId") Long userId, @Param("searchKey") String searchKey);
}




