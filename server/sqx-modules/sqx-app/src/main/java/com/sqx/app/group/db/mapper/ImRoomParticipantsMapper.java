package com.sqx.app.group.db.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sqx.app.group.db.domain.bo.GroupUserListBo;
import com.sqx.app.group.db.domain.entity.ImChatRooms;
import com.sqx.app.group.db.domain.entity.ImRoomParticipants;
import com.sqx.app.group.db.domain.vo.GroupUserListVo;
import com.sqx.app.group.db.domain.vo.ImChatRoomsVo;
import com.sqx.domain.db.entity.UserEntity;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
* @author Administrator
* @description 针对表【im_room_participants(聊天室参与者表)】的数据库操作Mapper
* @createDate 2024-07-25 15:26:25
* @Entity com.sqx.domain.repository.entity.im.ImRoomParticipants
*/
public interface ImRoomParticipantsMapper extends BaseMapper<ImRoomParticipants> {

    List<ImChatRoomsVo> getMyGroupList(@Param("userId") Long userId, @Param("query") String query);

    List<GroupUserListVo> groupUserList(@Param("param") GroupUserListBo groupUserListBo);

    List<Long> getUserIdList(@Param("groupId") String groupId);

    void deleteUserMessage(@Param("groupId") Long groupId, @Param("targetUserId") Long targetUserId);
}




