package com.sqx.app.history.db.domain.bo;

import com.sqx.common.mybatis.domain.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotNull;

/**
 * @author chengming
 * @since 2025/7/30
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class UserChatHistoryBo extends PageParam {

    @Schema(description = "发送用户id")
    @NotNull(message = "发送用户id不能为空")
    private Long senderUserId;

    @Schema(description = "接收用户id")
    @NotNull(message = "接收用户id不能为空")
    private Long receiverUserId;

    @Schema(description = "消息内容")
    private String content;
}
