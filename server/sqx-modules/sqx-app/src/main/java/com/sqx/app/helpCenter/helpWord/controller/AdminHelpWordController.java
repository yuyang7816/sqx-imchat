package com.sqx.app.helpCenter.helpWord.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.helpCenter.helpWord.domain.vo.HelpWordVo;
import com.sqx.app.helpCenter.helpWord.domain.bo.HelpWordInfoBo;
import com.sqx.app.helpCenter.helpWord.domain.bo.HelpWordPageBo;
import com.sqx.app.helpCenter.helpWord.domain.bo.HelpWordSaveBo;
import com.sqx.app.helpCenter.helpWord.domain.bo.HelpWordUpdateBo;
import com.sqx.app.helpCenter.helpWord.service.HelpWordService;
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
 * @since 2025-07-04 10:24:01
 */
@Tag(name = "管理端-帮助中心", description = "管理端-帮助中心")
@RestController
@RequestMapping("/admin/helpWord")
public class AdminHelpWordController {

    @Resource
    private HelpWordService helpWordService;

    /**
     * 保存
     */
    @Operation(summary = "保存")
    @PostMapping("save")
    public Result<Void> save(@RequestBody @Validated HelpWordSaveBo helpWordSaveBo) {
        helpWordService.saveInfo(helpWordSaveBo);
        return Result.success();
    }

    /**
     * 列表
     */
    @Operation(summary = "列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = HelpWordVo.class)))
    @PostMapping("page")
    public Result<IPage<HelpWordVo>> page(@RequestBody @Validated HelpWordPageBo helpWordPageBo) {
        IPage<HelpWordVo> voIPage = helpWordService.pageInfo(helpWordPageBo);
        return Result.success(voIPage);
    }

    /**
     * 信息
     */
    @Operation(summary = "信息")
    @ApiResponse(content = @Content(schema = @Schema(implementation = HelpWordVo.class)))
    @PostMapping("info")
    public Result<HelpWordVo> info(@RequestBody @Validated HelpWordInfoBo helpWordInfoBo) {
        HelpWordVo vo = helpWordService.info(helpWordInfoBo);
        return Result.success(vo);
    }

    /**
     * 更新
     */
    @Operation(summary = "更新")
    @PostMapping("update")
    public Result<Void> update(@RequestBody @Validated HelpWordUpdateBo helpWordUpdateBo) {
        helpWordService.updateInfo(helpWordUpdateBo);
        return Result.success();
    }

    /**
     * 删除
     */
    @Operation(summary = "删除")
    @PostMapping("delete")
    public Result<Void> delete(@RequestBody @Validated HelpWordInfoBo helpWordInfoBo) {
        helpWordService.delete(helpWordInfoBo);
        return Result.success();
    }
}
