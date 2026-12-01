package com.sqx.app.friend.db.domain.vo;

import com.sqx.domain.db.entity.UserEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

/**
 * @author chengming
 * @since 2025/6/3
 */
@Data
public class FriendListVo {

    @Schema(description = "好友列表")
    private List<FriendVO> friendList;

    @Schema(description = "好友数量")
    private Integer friendSize;

    @Data
    public static class FriendVO {
        @Schema(description = "首字母")
        private String firstLetter;

        @Schema(description = "用户列表")
        private List<UserEntity> userEntityList = new ArrayList<>();
    }
}
