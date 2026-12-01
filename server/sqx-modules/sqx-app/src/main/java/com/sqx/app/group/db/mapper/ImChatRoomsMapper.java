package com.sqx.app.group.db.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.group.db.domain.bo.GroupPageBo;
import com.sqx.app.group.db.domain.entity.ImChatRooms;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
* @author Administrator
* @description 针对表【im_chat_rooms(聊天室表（群聊）)】的数据库操作Mapper
* @createDate 2024-07-25 15:24:45
* @Entity com.sqx.domain.repository.entity.im.ImChatRooms
*/
public interface ImChatRoomsMapper extends BaseMapper<ImChatRooms> {

    IPage<ImChatRooms> pageInfo(Page<ImChatRooms> initPage, @Param("param") GroupPageBo groupPageBo);

    List<Long> findUserChatRoomsIds(@Param("userId") Long userId);

    List<String> findUserAvatarList(@Param("id") Long id);
}




