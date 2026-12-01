package com.sqx.app.friend.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.friend.db.domain.bo.FriendSearchBo;
import com.sqx.app.friend.db.domain.bo.GroupFriendListBo;
import com.sqx.app.friend.db.domain.bo.IndexSearchBo;
import com.sqx.app.friend.db.domain.bo.UpdateRemarkBo;
import com.sqx.app.friend.db.domain.vo.FriendListVo;
import com.sqx.app.friend.db.domain.vo.GroupFriendVo;
import com.sqx.app.friend.db.domain.vo.IndexSearchVo;
import com.sqx.common.core.domain.Result;
import com.sqx.domain.db.entity.UserEntity;

import java.util.List;

/**
 * @author chengming
 * @since 2024/7/24
 */
public interface FriendService {
    Result<IPage<UserEntity>> friendPage(Long page, Long limit, Long userId);

    Result delete(Long userId, Long deleteUserId);

    Result info(Long userId);

    FriendListVo friendList(Long userId, String firstLetter);

    List<UserEntity> search(FriendSearchBo friendSearchBo);

    void updateRemark(UpdateRemarkBo updateRemarkBo);

    IndexSearchVo indexSearch(IndexSearchBo indexSearchBo);

    List<GroupFriendVo> groupFriendList(GroupFriendListBo groupFriendListBo);

}
