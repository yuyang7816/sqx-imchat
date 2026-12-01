package com.sqx.app.friend.db.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * @author chengming
 * @since 2025/7/3
 */
@Data
public class IndexSearchBo {

    @Schema(description = "用户id")
    private Long userId;

    @Schema(description = "搜索关键词 好友名称 好友备注 群组名称 聊天记录")
    @NotBlank(message = "请输入搜索词")
    private String query;
}
