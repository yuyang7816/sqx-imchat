package com.sqx.app.wallet.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.wallet.db.domain.bo.UpdateUserMoneyBO;
import com.sqx.app.wallet.db.domain.bo.UserMoneyDetailsBO;
import com.sqx.app.wallet.db.domain.vo.UserMoneyDetailsVO;
import com.sqx.app.wallet.service.WalletService;
import com.sqx.common.core.domain.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * @author chengming
 * @since 2024/8/1
 */
@Tag(name = "管理端-钱包")
@RestController
@RequestMapping("admin/wallet")
public class AdminWalletController {
    @Resource
    private WalletService walletService;
    //
    //@Operation(summary = "管理平台确认提现")
    //@GetMapping(value = "/confirmCashOut")
    //public Result confirmCashOut(Long cashOutId) {
    //    return walletService.confirmCashOut(cashOutId);
    //}
    //

    @Operation(summary = "钱包明细")
    @GetMapping("userMoneyDetails")
    public Result<IPage<UserMoneyDetailsVO>> userMoneyDetails(@Validated UserMoneyDetailsBO userMoneyDetailsBO) {
        IPage<UserMoneyDetailsVO> voiPage = walletService.userMoneyDetails(userMoneyDetailsBO);
        return Result.success(voiPage);
    }

    @Operation(summary = "修改用户余额")
    @GetMapping("updateUserMoney")
    public Result<Void> updateUserMoney(@Validated UpdateUserMoneyBO updateUserMoneyBO) {
        walletService.updateUserMoney(updateUserMoneyBO);
        return Result.success();
    }
}
