package com.sqx.app.friend.db.domain.vo;

import com.sqx.app.group.db.domain.vo.ImChatRoomsVo;
import com.sqx.app.history.db.domain.vo.ImMessageVo;
import com.sqx.domain.db.entity.UserEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author chengming
 * @since 2025/7/3
 */
@Data
public class IndexSearchVo {

    @Schema(description = "好友列表")
    private List<UserEntity> userEntityList;

    @Schema(description = "群组列表")
    private List<ImChatRoomsVo> imChatRoomsVoList;

    @Schema(description = "消息列表")
    private List<ImMessageVo> messageList;
}
