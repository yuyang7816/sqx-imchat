package com.sqx.app.complaint.controller;

import com.sqx.app.complaint.db.domain.bo.ComplaintReasonPageBo;
import com.sqx.app.complaint.service.ComplaintReasonService;
import com.sqx.common.core.domain.Result;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * @author chengming
 * @since 2024/10/11
 *
 * 用户端-投诉原因
 */
@Tag(name = "用户端-投诉原因")
@RestController
@RequestMapping("app/complaintReason")
public class AppComplaintReasonController {

    @Resource
    private ComplaintReasonService complaintReasonService;

    /**
     * 列表
     */
    @PostMapping("page")
    public Result<?> page(@RequestBody ComplaintReasonPageBo complaintReasonPageBo) {
        return complaintReasonService.pageInfo(complaintReasonPageBo);
    }
}
