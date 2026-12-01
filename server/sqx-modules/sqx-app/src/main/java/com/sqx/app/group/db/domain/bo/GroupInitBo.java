package com.sqx.app.group.db.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author chengming
 * @since 2024/7/26
 */
@Data
public class GroupInitBo {

    @Schema(description = "发起人用户id", hidden = true)
    private Long ownerUserId;

    @Schema(description = "发起人用户名", hidden = true)
    private String ownerUserName;

    @Schema(description = "参与者用户id列表")
    private List<Long> userIdList;
}
