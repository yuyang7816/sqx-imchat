package com.sqx.app.friend.db.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.bouncycastle.cert.dane.DANEEntry;

import javax.validation.constraints.NotNull;

/**
 * @author chengming
 * @since 2025/6/23
 */
@Data
public class UpdateRemarkBo {

    @Schema(description = "当前用户id", hidden = true)
    private Long currUserId;

    @Schema(description = "要修改的用户id")
    @NotNull(message = "用户ID不能为空")
    private Long userId;

    @Schema(description = "备注")
    private String remark;
}
