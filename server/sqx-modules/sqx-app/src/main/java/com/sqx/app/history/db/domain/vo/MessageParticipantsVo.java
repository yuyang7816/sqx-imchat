package com.sqx.app.history.db.domain.vo;

import com.sqx.app.history.db.domain.entity.ImMessageParticipants;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author chengming
 * @since 2024/10/11
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class MessageParticipantsVo extends ImMessageParticipants {

    /**
     * 用户名称
     */
    private String userName;

    /**
     * 用户头像
     */
    private String avatar;
}
