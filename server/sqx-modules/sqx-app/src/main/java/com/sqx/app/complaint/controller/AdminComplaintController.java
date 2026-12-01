package com.sqx.app.complaint.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.complaint.db.domain.bo.ComplaintPageBo;
import com.sqx.app.complaint.db.domain.bo.ComplaintUpdateBo;
import com.sqx.app.complaint.db.domain.vo.ImComplaintVo;
import com.sqx.app.complaint.service.ComplaintService;
import com.sqx.common.core.domain.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * @author chengming
 * @since 2024/7/29
 */
@Tag(name = "管理端-投诉", description = "管理端-投诉")
@RestController
@RequestMapping("admin/complaint")
public class AdminComplaintController {
    @Resource
    private ComplaintService complaintService;

    @Operation(summary = "投诉列表")
    @GetMapping("page")
    public Result<IPage<ImComplaintVo>> page(ComplaintPageBo complaintPageBo) {
        return complaintService.page(complaintPageBo);
    }

    @Operation(summary = "处理投诉")
    @PostMapping("updateComplaint")
    public Result updateComplaint(@RequestBody @Validated ComplaintUpdateBo complaintUpdateBo) {
        return complaintService.updateComplaint(complaintUpdateBo);
    }
}
