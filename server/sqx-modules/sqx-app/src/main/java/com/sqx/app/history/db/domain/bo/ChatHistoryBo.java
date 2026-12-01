package com.sqx.app.history.db.domain.bo;

import com.sqx.common.mybatis.domain.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author chengming
 * @since 2025/7/30
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class ChatHistoryBo extends PageParam {

    @Schema(description = "用户昵称")
    private String userName;

    @Schema(description = "用户id")
    private Long userId;
}
