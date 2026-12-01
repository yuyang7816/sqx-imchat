package com.sqx.app.history.db.domain.bo;

import com.sqx.common.mybatis.domain.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2025/7/18
 */
@Data
public class GroupHistoryBo extends PageParam {

    @Schema(description = "用户id")
    private Long userId;

    @Schema(description = "用户名")
    private String userName;

    @Schema(description = "群组id")
    private Long groupId;

    @Schema(description = "群组名称")
    private String groupName;

    @Schema(description = "聊天内容")
    private String content;
}
