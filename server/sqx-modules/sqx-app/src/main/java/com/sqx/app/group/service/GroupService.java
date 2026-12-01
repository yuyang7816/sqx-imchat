package com.sqx.app.group.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.group.db.domain.bo.*;
import com.sqx.app.group.db.domain.entity.ImChatRooms;
import com.sqx.app.group.db.domain.vo.GroupUserListVo;
import com.sqx.app.group.db.domain.vo.ImChatRoomsVo;
import com.sqx.common.core.domain.Result;
import com.sqx.domain.db.entity.UserEntity;

import java.util.List;

/**
 * @author chengming
 * @since 2024/7/26
 */
public interface GroupService {
    Result getMyGroupList(Long userId);

    Result addGroup(GroupAddBo groupAddBo);

    Result leaveGroup(GroupLeaveBo groupLeaveBo);

    Result disbandGroup(GroupDisbandBo groupDisbandBo);

    Result initGroup(GroupInitBo groupInitBo);

    Result inviteAddGroup(GroupInviteAddBo groupInviteAddBo);

    Result update(GroupUpdateBo groupUpdateBo);

    Result updateGroupRequests(GroupRequestsUpdateBo groupRequestsUpdateBo);

    Result groupRequestsList(Long page, Long limit, Long groupId);

    Result changeGroupOwner(GroupChangeOwnerBo groupChangeOwnerBo);

    Result<IPage<ImChatRoomsVo>> page(GroupPageBo groupPageBo);

    Result<?> updateStatus(GroupUpdateStatusBo groupUpdateStatusBo);

    List<GroupUserListVo> groupUserList(GroupUserListBo groupUserListBo);

    ImChatRooms info(Long groupId);

    void kickOutGroup(GroupKickOutBo groupKickOutBo);
}
