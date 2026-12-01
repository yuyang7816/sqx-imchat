package com.sqx.app.withdrawal.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.withdrawal.domain.bo.*;
import com.sqx.app.withdrawal.domain.vo.WithdrawalStatisticsVo;
import com.sqx.app.withdrawal.domain.vo.WithdrawalVo;
import com.sqx.app.withdrawal.service.WithdrawalService;
import com.sqx.common.core.domain.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 *  前端控制器
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-20 14:34:30
 */
@Tag(name = "管理端-提现记录", description = "管理端-提现记录")
@RestController
@RequestMapping("/admin/withdrawal")
public class AdminWithdrawalController {

    @Resource
    private WithdrawalService withdrawalService;

    /**
     * 保存
     */
    @Operation(summary = "保存")
    @PostMapping("save")
    public Result<Void> save(@RequestBody @Validated WithdrawalSaveBo withdrawalSaveBo) {
        withdrawalService.saveInfo(withdrawalSaveBo);
        return Result.success();
    }

    /**
     * 列表
     */
    @Operation(summary = "列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = WithdrawalVo.class)))
    @PostMapping("page")
    public Result<IPage<WithdrawalVo>> page(@RequestBody @Validated WithdrawalPageBo withdrawalPageBo) {
        IPage<WithdrawalVo> voIPage = withdrawalService.pageInfo(withdrawalPageBo);
        return Result.success(voIPage);
    }

    /**
     * 信息
     */
    @Operation(summary = "信息")
    @ApiResponse(content = @Content(schema = @Schema(implementation = WithdrawalVo.class)))
    @PostMapping("info")
    public Result<WithdrawalVo> info(@RequestBody @Validated WithdrawalInfoBo withdrawalInfoBo) {
        WithdrawalVo vo = withdrawalService.info(withdrawalInfoBo);
        return Result.success(vo);
    }

    /**
     * 更新
     */
    @Operation(summary = "更新")
    @PostMapping("update")
    public Result<Void> update(@RequestBody @Validated WithdrawalUpdateBo withdrawalUpdateBo) {
        withdrawalService.updateInfo(withdrawalUpdateBo);
        return Result.success();
    }

    /**
     * 删除
     */
    @Operation(summary = "删除")
    @PostMapping("delete")
    public Result<Void> delete(@RequestBody @Validated WithdrawalInfoBo withdrawalInfoBo) {
        withdrawalService.delete(withdrawalInfoBo);
        return Result.success();
    }

    /**
     * 确认转账
     */
    @Operation(summary = "确认转账")
    @PostMapping("confirm")
    public Result<Void> confirm(@RequestBody @Validated WithdrawalConfirmBo withdrawalConfirmBo) {
        withdrawalService.confirm(withdrawalConfirmBo);
        return Result.success();
    }

    @Operation(summary = "提现统计")
    @PostMapping("statistics")
    public Result<WithdrawalStatisticsVo> statistics(@RequestBody @Validated WithdrawalStatisticsBo withdrawalStatisticsBo) {
        WithdrawalStatisticsVo vo = withdrawalService.statistics(withdrawalStatisticsBo);
        return Result.success(vo);
    }
}
