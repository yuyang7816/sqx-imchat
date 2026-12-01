package com.sqx.app.complaint.db.domain.bo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author chengming
 * @since 2024/7/29
 */
@Data
public class ComplaintUpdateBo {

    @Schema(description = "处理人id")
    private Long handlerId;

    /**
     * id
     */
    @Schema(description = "id")
    private Long id;
    
    /**
     * 目标id
     */
    @Schema(description = "目标id")
    private Long targetId;

    /**
     * 1用户 2群组
     */
    @Schema(description = "目标类型 1用户 2群组")
    private Long targetType;

    /**
     * 状态1等待处理 2封禁账号 3已驳回 4通过但不做处理
     */
    @Schema(description = "状态1等待处理 2封禁账号 3已驳回 4通过但不做处理")
    private Integer status;

    /**
     * 处理反馈
     */
    @Schema(description = "处理反馈")
    private String feedback;

    /**
     * 创建时间
     */
    @Schema(description = "create_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @Schema(description = "update_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;
}
