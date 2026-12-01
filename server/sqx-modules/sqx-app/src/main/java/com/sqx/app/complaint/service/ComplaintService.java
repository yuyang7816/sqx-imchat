package com.sqx.app.complaint.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.complaint.db.domain.bo.ComplaintPageBo;
import com.sqx.app.complaint.db.domain.bo.ComplaintSaveBo;
import com.sqx.app.complaint.db.domain.bo.ComplaintUpdateBo;
import com.sqx.app.complaint.db.domain.vo.ImComplaintVo;
import com.sqx.common.core.domain.Result;

/**
 * @author chengming
 * @since 2024/7/29
 */
public interface ComplaintService {
    Result save(ComplaintSaveBo complaintSaveBo);

    Result<IPage<ImComplaintVo>> page(ComplaintPageBo complaintPageBo);

    Result updateComplaint(ComplaintUpdateBo complaintUpdateBo);

}
