package com.sqx.app.group.db.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2024/7/26
 */
@Data
public class GroupUpdateBo {
    @Schema(description = "用户id")
    private Long userId;

    @Schema(description = "群组id")
    private Long groupId;

    @Schema(description = "群组管理员id")
    private Long ownerUserId;

    @Schema(description = "群组名称")
    private String groupName;

    @Schema(description = "群组二维码")
    private String qrCode;

    @Schema(description = "群组公告")
    private String notice;

    @Schema(description = "群组公告图片")
    private String noticeImg;
}
