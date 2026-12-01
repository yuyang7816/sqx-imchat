package com.sqx.app.group.db.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @author chengming
 * @since 2025/7/21
 */
@Data
public class GroupUserListBo {

    @Schema(description = "群组id")
    @NotNull(message = "群组id不能为空")
    private Long groupId;

    @Schema(description = "用户名称")
    private String userName;

    @Schema(description = "手机号")
    private String phone;
}
