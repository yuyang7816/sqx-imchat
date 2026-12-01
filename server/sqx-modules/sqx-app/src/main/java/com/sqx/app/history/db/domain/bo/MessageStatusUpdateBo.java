package com.sqx.app.history.db.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author chengming
 * @since 2024/8/5
 */
@Data
public class MessageStatusUpdateBo {

    @Schema(description = "消息id列表")
    private List<Long> messageIdList;
}
