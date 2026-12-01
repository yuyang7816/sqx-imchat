package com.sqx.app.friend.controller;

import com.sqx.app.friend.db.domain.bo.FriendAddBo;
import com.sqx.app.friend.db.domain.vo.FriendInfoVO;
import com.sqx.app.friend.db.domain.vo.FriendListVo;
import com.sqx.app.friend.service.FriendRequestService;
import com.sqx.common.core.domain.Result;
import com.sqx.common.shiro.app.annotation.Login;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * @author chengming
 * @since 2024/7/25
 */
@Tag(name = "用户端-好友请求", description= "用户端-好友请求")
@RestController
@RequestMapping("app/friendRequest")
public class AppFriendRequestController {
    @Resource
    private FriendRequestService friendRequestService;

    @Operation(summary = "发起好友请求")
    @PostMapping("add")
    public Result add(@RequestBody FriendAddBo friendAddBo) {
        return friendRequestService.add(friendAddBo);
    }

    @Login
    @Operation(summary = "处理好友请求")
    @GetMapping("optFriendRequest")
    public Result optFriendRequest(Long friendRequestId, Integer status) {
        return friendRequestService.optFriendRequest(friendRequestId, status);
    }

    @Login
    @Operation(summary = "好友请求列表")
    @GetMapping("list")
    public Result list(@RequestAttribute("userId") Long userId, Long page, Long limit) {
        return friendRequestService.list(page, limit, userId);
    }
}
