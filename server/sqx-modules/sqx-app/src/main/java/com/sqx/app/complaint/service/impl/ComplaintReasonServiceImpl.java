package com.sqx.app.complaint.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.complaint.db.domain.bo.ComplaintReasonInfoBo;
import com.sqx.app.complaint.db.domain.bo.ComplaintReasonPageBo;
import com.sqx.app.complaint.db.domain.bo.ComplaintReasonSaveBo;
import com.sqx.app.complaint.db.domain.bo.ComplaintReasonUpdateBo;
import com.sqx.app.complaint.service.ComplaintReasonService;
import com.sqx.common.core.domain.Result;
import com.sqx.common.core.exception.SqxException;
import com.sqx.common.mybatis.utils.PageUtil;
import com.sqx.app.complaint.db.domain.entity.ImComplaintReason;
import com.sqx.app.complaint.db.service.IImComplaintReasonService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Objects;

/**
 * @author chengming
 * @since 2025/5/21
 */
@Service
public class ComplaintReasonServiceImpl implements ComplaintReasonService {
    @Resource
    private IImComplaintReasonService iImComplaintReasonService;

    @Override
    public Result<?> saveInfo(ComplaintReasonSaveBo complaintReasonSaveBo) {
        boolean exists = iImComplaintReasonService.exists(new QueryWrapper<ImComplaintReason>()
                .lambda()
                .eq(ImComplaintReason::getReason, complaintReasonSaveBo.getReason())
        );
        if (exists) {
            throw new SqxException("投诉原因已存在");
        }

        ImComplaintReason complaintReason = new ImComplaintReason();
        BeanUtils.copyProperties(complaintReasonSaveBo,complaintReason);

        iImComplaintReasonService.save(complaintReason);
        return Result.success();
    }

    @Override
    public Result<?> pageInfo(ComplaintReasonPageBo complaintReasonPageBo) {
        Page<ImComplaintReason> initPage = PageUtil.initPage(complaintReasonPageBo.getPage(), complaintReasonPageBo.getLimit());

        QueryWrapper<ImComplaintReason> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .like(StringUtils.isNotBlank(complaintReasonPageBo.getReason()), ImComplaintReason::getReason, complaintReasonPageBo.getReason())
                .orderByDesc(ImComplaintReason::getCreateTime);

        IPage<ImComplaintReason> iPage = iImComplaintReasonService.page(initPage, queryWrapper);
        return Result.success(iPage);
    }

    @Override
    public Result<?> info(ComplaintReasonInfoBo complaintReasonInfoBo) {
        ImComplaintReason complaintReason = iImComplaintReasonService.getById(complaintReasonInfoBo.getId());
        if (Objects.isNull(complaintReason)) {
            throw new SqxException("投诉原因不存在");
        }

        return Result.success(complaintReason);
    }

    @Override
    public Result<?> updateInfo(ComplaintReasonUpdateBo complaintReasonUpdateBo) {
        ImComplaintReason complaintReason = new ImComplaintReason();
        BeanUtils.copyProperties(complaintReasonUpdateBo, complaintReason);

        iImComplaintReasonService.updateById(complaintReason);
        return Result.success();
    }

    @Override
    public Result<?> delete(ComplaintReasonInfoBo complaintReasonInfoBo) {
        iImComplaintReasonService.removeById(complaintReasonInfoBo.getId());
        return Result.success();
    }
}
