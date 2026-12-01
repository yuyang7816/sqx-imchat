package com.sqx.app.index.controller;

import com.sqx.app.index.domain.bo.UserAnalysisBO;
import com.sqx.app.index.domain.vo.HomeStatisticsVO;
import com.sqx.app.index.domain.vo.UserAnalysisVO;
import com.sqx.app.index.service.IndexService;
import com.sqx.common.core.domain.Result;
import com.sqx.common.shiro.app.annotation.Login;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * @author chengming
 * @since 2025/7/9
 */
@Tag(name = "管理端-首页")
@RestController
@RequestMapping("/admin/index")
public class AdminIndexController {

    @Autowired
    private IndexService indexService;

    @Operation(summary = "首页统计")
    @GetMapping("homeStatistics")
    public Result<HomeStatisticsVO> homeStatistics() {
        HomeStatisticsVO vo = indexService.homeStatistics();
        return Result.success(vo);
    }

    @Operation(summary = "用户分析")
    @GetMapping("userAnalysis")
    public Result<UserAnalysisVO> userAnalysis(UserAnalysisBO userAnalysisBO) {
        UserAnalysisVO vo = indexService.userAnalysis(userAnalysisBO);
        return Result.success(vo);
    }
}
