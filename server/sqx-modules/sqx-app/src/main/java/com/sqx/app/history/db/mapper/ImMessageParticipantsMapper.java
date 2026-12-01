package com.sqx.app.history.db.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sqx.app.history.db.domain.entity.ImMessageParticipants;
import com.sqx.app.history.db.domain.entity.ImMessages;
import com.sqx.app.history.db.domain.vo.MessageParticipantsVo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
* @author Administrator
* @description 针对表【im_message_participants(消息参与者表)】的数据库操作Mapper
* @createDate 2024-07-25 11:20:26
* @Entity com.sqx.domain.repository.entity.im.ImMessageParticipants
*/
public interface ImMessageParticipantsMapper extends BaseMapper<ImMessageParticipants> {

    List<MessageParticipantsVo> getList(@Param("messageId") Long messageId);

    List<ImMessages> findUserChatRoomMessage(@Param("userId") Long userId, @Param("chatRoomIds") List<Long> chatRoomIds);

    Long countGroupUnreadNum(@Param("userId") Long userId, @Param("groupId") Long groupId);

    void updateGroupReadStatus(@Param("userId") Long userId, @Param("groupId") Long groupId);
}




