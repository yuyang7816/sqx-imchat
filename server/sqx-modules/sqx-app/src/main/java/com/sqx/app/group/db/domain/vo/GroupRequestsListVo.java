package com.sqx.app.group.db.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author chengming
 * @since 2024/7/29
 */
@Data
public class GroupRequestsListVo {

    /**
     * id
     */
    @Schema(description =  "id")
    private Long id;

    /**
     * 用户id
     */
    @Schema(description =  "用户id")
    private Long userId;

    @Schema(description = "用户名称")
    private String userName;

    @Schema(description = "用户头像")
    private String userAvatar;

    /**
     * 群组id
     */
    @Schema(description =  "群组id")
    private Long groupId;

    /**
     * 邀请人id
     */
    @Schema(description =  "邀请人id")
    private Long inviterId;

    @Schema(description = "邀请人名称")
    private String inviterName;

    @Schema(description = "邀请人名称头像")
    private String inviterAvatar;

    /**
     * 说明
     */
    @Schema(description =  "说明")
    private String description;

    /**
     * 处理人id
     */
    @Schema(description =  "处理人id")
    private Long handlerId;

    @Schema(description = "处理人名称")
    private String handlerName;

    @Schema(description = "处理人头像")
    private String handlerAvatar;

    /**
     * 状态 1待验证 2同意 3拒绝
     */
    @Schema(description =  "状态 1待验证 2同意 3拒绝")
    private Integer status;

    /**
     * 创建时间
     */
    @Schema(description =  "创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @Schema(description =  "更新时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;
}
