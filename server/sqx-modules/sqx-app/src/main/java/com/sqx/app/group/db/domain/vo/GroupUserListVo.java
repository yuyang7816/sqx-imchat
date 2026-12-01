package com.sqx.app.group.db.domain.vo;

import com.aliyuncs.ram.model.v20150501.GetUserResponse;
import com.sqx.domain.db.entity.UserEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author chengming
 * @since 2025/7/21
 */
@Data
public class GroupUserListVo extends UserEntity {

    @Schema(description = "进群时间")
    private LocalDateTime joinTime;
}
