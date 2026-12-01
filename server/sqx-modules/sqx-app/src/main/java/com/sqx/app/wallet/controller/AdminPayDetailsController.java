package com.sqx.app.wallet.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.getui.push.v2.sdk.dto.res.statistic.UserStatisticDTO;
import com.sqx.app.index.domain.bo.UserAnalysisBO;
import com.sqx.app.wallet.db.domain.bo.PayStatisticsBo;
import com.sqx.app.wallet.db.domain.vo.PayDetailsVo;
import com.sqx.app.wallet.db.domain.bo.PayDetailsInfoBo;
import com.sqx.app.wallet.db.domain.bo.PayDetailsPageBo;
import com.sqx.app.wallet.db.domain.vo.PayStatisticsVo;
import com.sqx.app.wallet.service.PayDetailsService;
import com.sqx.common.core.domain.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import javax.annotation.Resource;
import java.util.List;

/**
 * 用户支付详情 前端控制器
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-20 15:56:10
 */
@Tag(name = "管理端-用户支付详情", description = "管理端-用户支付详情")
@RestController
@RequestMapping("/admin/payDetails")
public class AdminPayDetailsController {

    @Resource
    private PayDetailsService payDetailsService;


    /**
     * 列表
     */
    @Operation(summary = "列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = PayDetailsVo.class)))
    @PostMapping("page")
    public Result<IPage<PayDetailsVo>> page(@RequestBody @Validated PayDetailsPageBo payDetailsPageBo) {
        IPage<PayDetailsVo> voIPage = payDetailsService.pageInfo(payDetailsPageBo);
        return Result.success(voIPage);
    }

    /**
     * 信息
     */
    @Operation(summary = "信息")
    @ApiResponse(content = @Content(schema = @Schema(implementation = PayDetailsVo.class)))
    @PostMapping("info")
    public Result<PayDetailsVo> info(@RequestBody @Validated PayDetailsInfoBo payDetailsInfoBo) {
        PayDetailsVo vo = payDetailsService.info(payDetailsInfoBo);
        return Result.success(vo);
    }

    /**
     * 删除
     */
    @Operation(summary = "删除")
    @PostMapping("delete")
    public Result<Void> delete(@RequestBody @Validated PayDetailsInfoBo payDetailsInfoBo) {
        payDetailsService.delete(payDetailsInfoBo);
        return Result.success();
    }

    @Operation(summary = "支付统计")
    @PostMapping("payStatistics")
    public Result<List<PayStatisticsVo>> payStatistics(@RequestBody @Validated PayStatisticsBo payStatisticsBo) {
        List<PayStatisticsVo> voList = payDetailsService.payStatistics(payStatisticsBo);
        return Result.success(voList);
    }
}
