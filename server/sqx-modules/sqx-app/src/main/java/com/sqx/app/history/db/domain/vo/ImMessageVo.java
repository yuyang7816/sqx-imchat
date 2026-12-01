package com.sqx.app.history.db.domain.vo;

import com.sqx.app.history.db.domain.entity.ImMessages;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author chengming
 * @since 2025/7/3
 */
@Data
public class ImMessageVo extends ImMessages {

    @Schema(description = "用户头像")
    private String avatar;

    @Schema(description = "用户名称")
    private String userName;

    @Schema(description = "好友备注")
    private String remark;

    @Schema(description = "群组名称")
    private String groupName;

    @Schema(description = "群组头像列表")
    private List<String> avatarList;
}
