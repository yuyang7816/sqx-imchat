package com.sqx.app.group.db.domain.vo;

import com.sqx.app.group.db.domain.entity.ImChatRooms;
import com.sqx.domain.db.entity.UserEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

/**
 * @author chengming
 * @since 2024/10/11
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class ImChatRoomsVo extends ImChatRooms {

    /**
     * 群主信息
     */
    @Schema(description = "群主信息")
    private UserEntity ownerUserInfo;

    @Schema(description = "九位群组成员头像列表")
    private List<String> avatarList;
}
