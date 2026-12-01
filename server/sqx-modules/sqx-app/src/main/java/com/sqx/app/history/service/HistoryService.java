package com.sqx.app.history.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.history.db.domain.bo.*;
import com.sqx.app.history.db.domain.vo.ChatHistoryVo;
import com.sqx.app.history.db.domain.vo.IndexHistoryListVo;
import com.sqx.app.history.db.domain.vo.MessagesVo;
import com.sqx.common.core.domain.Result;

import java.util.List;

/**
 * @author chengming
 * @since 2024/7/26
 */
public interface HistoryService {
    Result getChatHistoryList(Long page, Long limit, Long userId, Long targetId, Integer type);

    Result getUnreadHistoryList(Long userId);

    Result updateMessageStatus(Long userId, MessageStatusUpdateBo messageStatusUpdateBo);

    Result clear(HistoryClearBo historyClearBo);

    Result<?> delete(Long id);

    Result<?> page(HistoryPageBo historyPageBo);

    IndexHistoryVo indexHistoryList(Long userId);

    Result<IPage<MessagesVo>> groupHistory(GroupHistoryBo groupHistoryBo);

    Result<IPage<MessagesVo>> userHistory(UserHistoryBo userHistoryBo);

    IPage<ChatHistoryVo> chatHistory(ChatHistoryBo chatHistoryBo);

    IPage<MessagesVo> userChatHistory(UserChatHistoryBo userChatHistoryBo);
}
