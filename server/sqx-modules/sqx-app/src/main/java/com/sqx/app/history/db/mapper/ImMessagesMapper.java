package com.sqx.app.history.db.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.history.db.domain.bo.*;
import com.sqx.app.history.db.domain.entity.ImMessages;
import com.sqx.app.history.db.domain.vo.*;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
* @author Administrator
* @description 针对表【im_messages(消息内容表)】的数据库操作Mapper
* @createDate 2024-07-25 11:16:39
* @Entity com.sqx.domain.repository.entity.im.ImMessages
*/
public interface ImMessagesMapper extends BaseMapper<ImMessages> {

    IPage<ImMessages> getUserChatHistoryList(Page<ImMessages> initPage, @Param("userId") Long userId, @Param("targetId") Long targetId);

    IPage<MessagesVo> getGroupChatHistoryList(Page<ImMessages> initPage, @Param("userId") Long userId, @Param("targetId") Long targetId, @Param("content") String content);

    List<ImMessagesDto> getUnreadHistoryList(@Param("userId") Long userId);

    IPage<MessagesVo> pageInfo(Page<ImMessages> initPage, @Param("param") HistoryPageBo historyPageBo);

    List<MessageParticipantsVo> getList(@Param("messageId") Long messageId);

    List<IndexHistoryListVo> indexHistoryList(@Param("userId") Long userId);

    OpUserInfoDto getOpUserInfo(@Param("userId") Long userId, @Param("opUserId") Long opUserId);

    List<ImMessageVo> searchUserMessage(@Param("userId") Long userId, @Param("query") String query);

    List<ImMessageVo> searchUserGroupMessage(@Param("userId") Long userId, @Param("query") String query);

    IPage<MessagesVo> groupHistory(Page<ImMessages> initPage, @Param("param") GroupHistoryBo groupHistoryBo);

    IPage<MessagesVo> userHistory(Page<Object> initPage, @Param("param") UserHistoryBo userHistoryBo);

    IPage<ChatHistoryVo> chatHistory(Page<ImMessages> initPage, @Param("param") ChatHistoryBo chatHistoryBo);

    IPage<MessagesVo> userChatHistory(Page<ImMessages> initPage, @Param("param") UserChatHistoryBo userChatHistoryBo);
}




