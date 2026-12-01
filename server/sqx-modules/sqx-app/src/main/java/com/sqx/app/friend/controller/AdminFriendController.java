package com.sqx.app.friend.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.friend.db.domain.vo.FriendListVo;
import com.sqx.app.friend.service.FriendService;
import com.sqx.common.core.domain.Result;
import com.sqx.domain.db.entity.UserEntity;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * @author chengming
 * @since 2024/7/24
 */
@Tag(name = "管理端-好友", description = "管理端-好友")
@RestController
@RequestMapping("/admin/friend")
public class AdminFriendController {
    @Resource
    private FriendService friendService;

    @Operation(summary = "好友列表（分页）")
    @GetMapping("page")
    public Result<IPage<UserEntity>> friendPage(Long page, Long limit, Long userId) {
        return friendService.friendPage(page, limit, userId);
    }

    @Operation(summary = "好友列表")
    @GetMapping("list")
    public Result<FriendListVo> friendList(Long userId, @RequestParam(required = false) String firstLetter) {
        FriendListVo friendList = friendService.friendList(userId, firstLetter);
        return Result.success(friendList);
    }

    @Operation(summary = "查看用户信息")
    @GetMapping("info")
    public Result info(Long userId) {
        return friendService.info(userId);
    }
}
