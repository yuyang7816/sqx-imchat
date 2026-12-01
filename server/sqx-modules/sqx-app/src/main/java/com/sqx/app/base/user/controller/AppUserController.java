package com.sqx.app.base.user.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.base.constants.BaseConstant;
import com.sqx.app.base.user.domain.bo.ForgetPasswordBO;
import com.sqx.app.base.user.domain.bo.UpdateUserBO;
import com.sqx.app.base.user.service.UserService;
import com.sqx.common.core.domain.Result;
import com.sqx.common.shiro.app.annotation.Login;
import com.sqx.domain.db.entity.UserEntity;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.NotBlank;

/**
 * @author chengming
 * @since 2025/4/24
 */
@Tag(name = "用户端-用户", description = "用户端-用户")
@RestController
@RequestMapping(BaseConstant.BASE_APP_PREFIX + "/user")
public class AppUserController {

    @Autowired
    private UserService userService;

    @Operation(summary = "获取当前登录用户信息")
    @Login
    @GetMapping("info")
    public Result<UserEntity> info(@RequestAttribute("userId") Long userId) {
        return userService.info(userId);
    }

    @Operation(summary = "根据id获取用户信息")
    @Login
    @GetMapping("getUserInfoById")
    public Result<UserEntity> getUserInfoById(Long userId) {
        return userService.info(userId);
    }

    @Operation(summary = "根据手机号获取用户信息")
    @Login
    @GetMapping("getUserInfoByPhone")
    public Result<UserEntity> getUserInfoByPhone(@NotBlank(message = "手机号不能为空") String phone) {
        return userService.getUserInfoByPhone(phone);
    }

    @Operation(summary = "根据用户Id/手机号获取用户信息")
    @Login
    @GetMapping("findUser")
    public Result<UserEntity> findUser(String param) {
        return userService.findUser(param);
    }

    @Operation(summary = "忘记密码")
    @PostMapping("forgetPassword")
    public Result<Void> forgetPassword(@RequestBody ForgetPasswordBO forgetPasswordBO) {
        return userService.forgetPassword(forgetPasswordBO);
    }

    @Operation(summary = "修改用户信息")
    @Login
    @PostMapping("update")
    public Result<UserEntity> update(@RequestBody @Validated UpdateUserBO updateUserBO) {
        userService.update(updateUserBO);
        return Result.success();
    }
}
