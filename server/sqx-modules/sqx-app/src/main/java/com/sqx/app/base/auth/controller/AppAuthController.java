package com.sqx.app.base.auth.controller;

import com.sqx.app.base.auth.domain.bo.PhoneCodeLoginBO;
import com.sqx.app.base.auth.domain.bo.PhonePasswordLoginBO;
import com.sqx.app.base.auth.domain.bo.PhoneRegisterBO;
import com.sqx.app.base.auth.domain.vo.LoginVO;
import com.sqx.app.base.auth.service.AppAuthService;
import com.sqx.app.base.constants.BaseConstant;
import com.sqx.common.core.domain.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author chengming
 * @since 2025/4/22
 */
@Tag(name = "用户端-登录", description = "用户端-登录")
@RestController
@RequestMapping(BaseConstant.BASE_APP_PREFIX + "/auth")
public class AppAuthController {

    @Autowired
    private AppAuthService appAuthService;

    @Operation(summary = "手机号密码登录")
    @PostMapping("phonePasswordLogin")
    public Result<LoginVO> phonePasswordLogin(@RequestBody PhonePasswordLoginBO phonePasswordLoginBO) {
        return appAuthService.phonePasswordLogin(phonePasswordLoginBO);
    }

    @Operation(summary = "手机号验证码登录（如果未注册会先注册）")
    @PostMapping("phoneCodeLogin")
    public Result<LoginVO> phoneCodeLogin(@RequestBody PhoneCodeLoginBO phoneCodeLoginBO) {
        return appAuthService.phoneCodeLogin(phoneCodeLoginBO);
    }

    @Operation(summary = "手机号注册")
    @PostMapping("phoneRegister")
    public Result<LoginVO> phoneRegister(@RequestBody PhoneRegisterBO phoneRegisterBO) {
        return appAuthService.phoneRegister(phoneRegisterBO);
    }
}