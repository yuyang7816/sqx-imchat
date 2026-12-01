package com.sqx.app.complaint.db.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

/**
 * @author chengming
 * @since 2024/7/29
 */
@Data
public class ComplaintSaveBo implements Serializable {

    /**
     * 投诉用户
     */
    @Schema(description = "投诉用户")
    private Long userId;

    /**
     * 目标id
     */
    @Schema(description = "目标id")
    private Long targetId;

    /**
     * 目标类型 1用户 2群组
     */
    @Schema(description = "目标类型 1用户 2群组 3用户反馈")
    private Long targetType;

    /**
     * 投诉原因
     */
    @Schema(description = "投诉原因")
    private String reason;

    /**
     * 投诉说明
     */
    @Schema(description = "投诉说明")
    private String instruction;

    /**
     * 图片 以逗号分隔
     */
    @Schema(description = "图片 以逗号分隔")
    private String imgUrl;
}
