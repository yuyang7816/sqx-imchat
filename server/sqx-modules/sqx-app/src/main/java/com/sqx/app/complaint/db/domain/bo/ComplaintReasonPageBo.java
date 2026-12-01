package com.sqx.app.complaint.db.domain.bo;

import com.sqx.common.mybatis.domain.PageParam;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author chengming
 * @since 2024/10/11
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class ComplaintReasonPageBo extends PageParam {

    /**
     * 投诉原因
     */
    private String reason;
}
