package com.sqx.app.complaint.db.domain.vo;

import com.sqx.app.complaint.db.domain.entity.ImComplaint;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author chengming
 * @since 2024/10/11
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class ImComplaintVo extends ImComplaint {

    /**
     * 投诉人用户名称
     */
    @Schema(description = "投诉人用户名称")
    private String userName;

    /**
     * 被投诉人名称
     */
    @Schema(description = "被投诉人名称")
    private String targetName;
}
