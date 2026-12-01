package com.sqx.app.history.controller;

import com.sqx.app.history.db.domain.bo.HistoryClearBo;
import com.sqx.app.history.db.domain.bo.HistoryPageBo;
import com.sqx.app.history.db.domain.bo.IndexHistoryVo;
import com.sqx.app.history.db.domain.bo.MessageStatusUpdateBo;
import com.sqx.app.history.db.domain.vo.IndexHistoryListVo;
import com.sqx.app.history.service.HistoryService;
import com.sqx.common.core.domain.Result;
import com.sqx.common.shiro.app.annotation.Login;
import com.sqx.common.shiro.utils.UserContextHolder;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author chengming
 * @since 2024/7/26
 */
@Tag(name = "用户端-聊天记录")
@RestController
@RequestMapping("app/history")
public class AppHistoryController {
    @Resource
    private HistoryService historyService;

    @Login
    @Operation(summary = "获取聊天记录")
    @GetMapping("page")
    public Result page(HistoryPageBo historyPageBo) {
        historyPageBo.setUserId(UserContextHolder.getAppUserId());
        return historyService.page(historyPageBo);
    }

    @Login
    @Operation(summary = "获取未读消息")
    @GetMapping("getUnreadHistoryList")
    public Result getUnreadHistoryList(@RequestAttribute("userId") Long userId) {
        return historyService.getUnreadHistoryList(userId);
    }

    @Login
    @Operation(summary = "修改消息状态")
    @PostMapping("updateMessageStatus")
    public Result updateMessageStatus(@RequestAttribute("userId") Long userId, @RequestBody MessageStatusUpdateBo messageStatusUpdateBo) {
        return historyService.updateMessageStatus(userId, messageStatusUpdateBo);
    }

    @Login
    @Operation(summary = "清空聊天记录")
    @PostMapping("clear")
    public Result clear(@RequestAttribute("userId") Long userId, @RequestBody @Validated HistoryClearBo historyClearBo) {
        historyClearBo.setUserId(userId);
        return historyService.clear(historyClearBo);
    }

    @Login
    @Operation(summary = "获取首页聊天记录")
    @PostMapping("indexHistoryList")
    public Result<IndexHistoryVo> indexHistoryList(@RequestAttribute("userId") Long userId) {
        IndexHistoryVo vo = historyService.indexHistoryList(userId);

        return Result.success(vo);
    }
}
