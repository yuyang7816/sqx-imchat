package com.sqx.app.wallet.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.wallet.db.domain.bo.*;
import com.sqx.app.wallet.db.entity.UserMoney;
import com.sqx.app.wallet.db.entity.UserMoneyDetails;
import com.sqx.app.wallet.service.WalletService;
import com.sqx.app.withdrawal.domain.vo.WithdrawalVo;
import com.sqx.common.core.domain.Result;
import com.sqx.common.shiro.app.annotation.Login;
import com.sqx.common.shiro.utils.UserContextHolder;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * @author chengming
 * @since 2024/7/23
 */
@Tag(name = "用户端-我的钱包")
@RestController
@RequestMapping("app/wallet")
public class AppWalletController {
    @Autowired
    private WalletService walletService;

    @Login
    @Operation(summary = "获取钱包详情")
    @GetMapping("info")
    public Result info(@RequestAttribute("userId") Long userId) {
        UserMoney userMoney = walletService.info(userId);
        return Result.success(userMoney);
    }

    @Login
    @Operation(summary = "资金记录")
    @GetMapping("fundDetail")
    public Result<IPage<UserMoneyDetails>> fundDetail(@RequestAttribute Long userId, FundDetailBo fundDetailBo) {
        fundDetailBo.setUserId(userId);
        IPage<UserMoneyDetails> voIPage = walletService.fundDetail(fundDetailBo);
        return Result.success(voIPage);
    }

    @Login
    @Operation(summary = "二维码付款")
    @PostMapping("payWithQrCode")
    public Result payWithQrCode(@RequestAttribute("userId") Long userId, @RequestBody @Validated PayWithQrCodeBo payWithQrCodeBo) {
        payWithQrCodeBo.setUserId(userId);
        return walletService.payWithQrCode(payWithQrCodeBo);
    }

    @Login
    @Operation(summary = "修改钱包密码")
    @PostMapping("updateWalletPassword")
    public Result<Void> updateWalletPassword(@RequestBody @Validated UpdateWalletPasswordBo updateWalletPasswordBo) {
        updateWalletPasswordBo.setUserId(UserContextHolder.getAppUserId());
        walletService.updateWalletPassword(updateWalletPasswordBo);
        return Result.success();
    }

    @Login
    @Operation(summary = "校验当前钱包密码")
    @PostMapping("checkWalletPassword")
    public Result<Boolean> checkWalletPassword(@RequestBody @Validated CheckWalletPasswordBo checkWalletPasswordBo) {
        boolean checked = walletService.checkWalletPassword(checkWalletPasswordBo);
        return Result.success(checked);
    }
}
