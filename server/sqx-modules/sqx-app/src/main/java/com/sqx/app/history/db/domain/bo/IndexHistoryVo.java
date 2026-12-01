package com.sqx.app.history.db.domain.bo;

import com.sqx.app.history.db.domain.vo.IndexHistoryListVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author chengming
 * @since 2025/7/4
 */
@Data
public class IndexHistoryVo {

    @Schema(description = "消息列表")
    private List<IndexHistoryListVo> voList;

    @Schema(description = "未读消息数")
    private Long allUnreadNum;
}
