package com.sqx.app.index.controller;

import com.sqx.app.index.service.IndexService;
import com.sqx.common.core.domain.Result;
import com.sqx.common.shiro.app.annotation.Login;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author chengming
 * @since 2025/7/9
 */
@Tag(name = "用户端-首页")
@RestController
@RequestMapping("/app/index")
public class AppIndexController {

    @Autowired
    private IndexService indexService;

    @Login
    @Operation(summary = "好友请求数")
    @GetMapping("getFriendNum")
    public Result<Long> getFriendNum() {
        Long num = indexService.getFriendNum();
        return Result.success(num);
    }

    @Login
    @Operation(summary = "朋友圈点赞和评论数")
    @GetMapping("getPostUnReadNum")
    public Result<Long> getPostUnReadNum() {
        Long num = indexService.getPostUnReadNum();
        return Result.success(num);
    }
}
