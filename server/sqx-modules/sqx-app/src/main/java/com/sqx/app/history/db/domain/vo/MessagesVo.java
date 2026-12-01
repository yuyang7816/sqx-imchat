package com.sqx.app.history.db.domain.vo;

import com.sqx.app.history.db.domain.entity.ImMessages;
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
public class MessagesVo extends ImMessages {

    //@Schema(description = "发送人用户名")
    //private String senderUserName;

    @Schema(description = "发送人头像")
    private String senderAvatar;

    @Schema(description = "发送人用户名")
    private String senderUserName;

    @Schema(description = "群组名称")
    private String groupName;

    //@Schema(description = "接收人头像")
    //private String targetAvatar;

    //@Schema(description = "好友备注")
    //private String remark;

    /**
     * 消息参与者列表
     */
    @Schema(description = "消息参与者列表")
    private List<MessageParticipantsVo> messageParticipantsVoList;
}
