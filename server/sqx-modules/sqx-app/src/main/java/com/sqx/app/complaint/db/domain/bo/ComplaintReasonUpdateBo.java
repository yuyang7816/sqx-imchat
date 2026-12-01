package com.sqx.app.complaint.db.domain.bo;

import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @author chengming
 * @since 2024/10/11
 */
@Data
public class ComplaintReasonUpdateBo {

    @NotNull(message = "id不能为空")
    private Long id;

    /**
     * 投诉原因
     */
    private String reason;
}
