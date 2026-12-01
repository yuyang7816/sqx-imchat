package com.sqx.app.friend.service;

import com.sqx.app.friend.db.domain.bo.FriendAddBo;
import com.sqx.app.friend.db.domain.vo.FriendInfoVO;
import com.sqx.common.core.domain.Result;

/**
 * @author chengming
 * @since 2024/7/25
 */
public interface FriendRequestService {
    Result add(FriendAddBo friendAddBo);

    Result optFriendRequest(Long friendRequestId, Integer status);

    Result list(Long page, Long limit, Long userId);
}
