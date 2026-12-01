package com.sqx.app.complaint.controller;

import com.sqx.app.complaint.db.domain.bo.ComplaintSaveBo;
import com.sqx.app.complaint.service.ComplaintService;
import com.sqx.common.core.domain.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * @author chengming
 * @since 2024/7/29
 */
@Tag(name = "用户端-投诉")
@RestController
@RequestMapping("app/complaint")
public class AppComplaintController {
    @Resource
    private ComplaintService complaintService;

    @Operation(summary = "提交投诉")
    @PostMapping("save")
    public Result save(@RequestBody @Validated ComplaintSaveBo complaintSaveBo) {
        return complaintService.save(complaintSaveBo);
    }

}
