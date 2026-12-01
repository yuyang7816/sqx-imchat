package com.sqx.app.helpCenter.helpClassify.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.helpCenter.helpClassify.domain.vo.HelpClassifyVo;
import com.sqx.app.helpCenter.helpClassify.domain.bo.HelpClassifyInfoBo;
import com.sqx.app.helpCenter.helpClassify.domain.bo.HelpClassifyPageBo;
import com.sqx.app.helpCenter.helpClassify.domain.bo.HelpClassifySaveBo;
import com.sqx.app.helpCenter.helpClassify.domain.bo.HelpClassifyUpdateBo;
import com.sqx.app.helpCenter.helpClassify.service.HelpClassifyService;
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

/**
 *  前端控制器
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-04 10:22:53
 */
@Tag(name = "管理端-帮助中心分类", description = "管理端-帮助中心分类")
@RestController
@RequestMapping("/admin/helpClassify")
public class AdminHelpClassifyController {

    @Resource
    private HelpClassifyService helpClassifyService;

    /**
     * 保存
     */
    @Operation(summary = "保存")
    @PostMapping("save")
    public Result<Void> save(@RequestBody @Validated HelpClassifySaveBo helpClassifySaveBo) {
        helpClassifyService.saveInfo(helpClassifySaveBo);
        return Result.success();
    }

    /**
     * 列表
     */
    @Operation(summary = "列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = HelpClassifyVo.class)))
    @PostMapping("page")
    public Result<IPage<HelpClassifyVo>> page(@RequestBody @Validated HelpClassifyPageBo helpClassifyPageBo) {
        IPage<HelpClassifyVo> voIPage = helpClassifyService.pageInfo(helpClassifyPageBo);
        return Result.success(voIPage);
    }

    /**
     * 信息
     */
    @Operation(summary = "信息")
    @ApiResponse(content = @Content(schema = @Schema(implementation = HelpClassifyVo.class)))
    @PostMapping("info")
    public Result<HelpClassifyVo> info(@RequestBody @Validated HelpClassifyInfoBo helpClassifyInfoBo) {
        HelpClassifyVo vo = helpClassifyService.info(helpClassifyInfoBo);
        return Result.success(vo);
    }

    /**
     * 更新
     */
    @Operation(summary = "更新")
    @PostMapping("update")
    public Result<Void> update(@RequestBody @Validated HelpClassifyUpdateBo helpClassifyUpdateBo) {
        helpClassifyService.updateInfo(helpClassifyUpdateBo);
        return Result.success();
    }

    /**
     * 删除
     */
    @Operation(summary = "删除")
    @PostMapping("delete")
    public Result<Void> delete(@RequestBody @Validated HelpClassifyInfoBo helpClassifyInfoBo) {
        helpClassifyService.delete(helpClassifyInfoBo);
        return Result.success();
    }
}
