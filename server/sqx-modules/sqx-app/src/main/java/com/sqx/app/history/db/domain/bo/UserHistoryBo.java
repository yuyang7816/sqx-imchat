package com.sqx.app.history.db.domain.bo;

import com.sqx.common.mybatis.domain.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.lang.reflect.ParameterizedType;

/**
 * @author chengming
 * @since 2025/7/21
 */
@Data
public class UserHistoryBo extends PageParam {

    @Schema(description = "用户id")
    private Long userId;

    @Schema(description = "用户名")
    private String userName;

    @Schema(description = "聊天内容")
    private String content;
}
