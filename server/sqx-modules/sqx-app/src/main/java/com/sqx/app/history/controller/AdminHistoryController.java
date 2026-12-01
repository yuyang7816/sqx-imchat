package com.sqx.app.history.controller;

import com.alipay.api.domain.ChatHistory;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.base.enums.AppError;
import com.sqx.app.history.db.domain.bo.*;
import com.sqx.app.history.db.domain.vo.ChatHistoryVo;
import com.sqx.app.history.db.domain.vo.MessagesVo;
import com.sqx.app.history.service.HistoryService;
import com.sqx.common.core.domain.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.apache.commons.lang3.EnumUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author chengming
 * @since 2024/7/26
 */
@Tag(name = "管理端-聊天记录")
@RestController
@RequestMapping("admin/history")
public class AdminHistoryController {
    @Resource
    private HistoryService historyService;

    @Operation(summary = "获取聊天记录")
    @GetMapping("page")
    public Result<?> page(HistoryPageBo historyPageBo) {
        return historyService.page(historyPageBo);
    }

    @Operation(summary = "删除聊天记录")
    @GetMapping("delete")
    public Result<?> delete(Long id) {
        return historyService.delete(id);
    }

    @Operation(summary = "群组聊天记录")
    @GetMapping("groupHistory")
    public Result<IPage<MessagesVo>> groupHistory(GroupHistoryBo groupHistoryBo) {
        return historyService.groupHistory(groupHistoryBo);
    }

    @Operation(summary = "用户聊天记录")
    @GetMapping("userHistory")
    public Result<IPage<MessagesVo>> userHistory(UserHistoryBo userHistoryBo) {
        return historyService.userHistory(userHistoryBo);
    }

    @Operation(summary = "聊天会话列表")
    @PostMapping("chatHistory")
    public Result<IPage<ChatHistoryVo>> chatHistory(@RequestBody ChatHistoryBo chatHistoryBo) {
        IPage<ChatHistoryVo> voIPage = historyService.chatHistory(chatHistoryBo);
        return Result.success(voIPage);
    }

    @Operation(summary = "用户聊天会话列表")
    @PostMapping("userChatHistory")
    public Result<IPage<MessagesVo>> userChatHistory(@RequestBody @Validated UserChatHistoryBo userChatHistoryBo) {
        IPage<MessagesVo> voIPage = historyService.userChatHistory(userChatHistoryBo);
        return Result.success(voIPage);
    }
}
