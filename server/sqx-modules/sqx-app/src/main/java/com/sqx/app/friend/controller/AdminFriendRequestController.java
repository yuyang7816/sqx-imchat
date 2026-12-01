package com.sqx.app.friend.controller;

import com.sqx.app.friend.service.FriendRequestService;
import com.sqx.common.core.domain.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * @author chengming
 * @since 2024/7/25
 */
@Tag(name = "管理端-好友请求", description= "管理端-好友请求")
@RestController
@RequestMapping("admin/friendRequest")
public class AdminFriendRequestController {
    @Resource
    private FriendRequestService friendRequestService;

    @Operation(summary = "好友请求列表")
    @GetMapping("list")
    public Result list(Long userId, Long page, Long limit) {
        return friendRequestService.list(page, limit, userId);
    }
}
