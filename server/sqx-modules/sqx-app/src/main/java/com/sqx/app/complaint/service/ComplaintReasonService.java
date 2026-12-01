package com.sqx.app.complaint.service;

import com.sqx.app.complaint.db.domain.bo.ComplaintReasonInfoBo;
import com.sqx.app.complaint.db.domain.bo.ComplaintReasonPageBo;
import com.sqx.app.complaint.db.domain.bo.ComplaintReasonSaveBo;
import com.sqx.app.complaint.db.domain.bo.ComplaintReasonUpdateBo;
import com.sqx.common.core.domain.Result;

/**
 * @author chengming
 * @since 2025/5/21
 */
public interface ComplaintReasonService {
    Result<?> saveInfo(ComplaintReasonSaveBo complaintReasonSaveBo);

    Result<?> pageInfo(ComplaintReasonPageBo complaintReasonPageBo);

    Result<?> info(ComplaintReasonInfoBo complaintReasonInfoBo);

    Result<?> updateInfo(ComplaintReasonUpdateBo complaintReasonUpdateBo);

    Result<?> delete(ComplaintReasonInfoBo complaintReasonInfoBo);
}
