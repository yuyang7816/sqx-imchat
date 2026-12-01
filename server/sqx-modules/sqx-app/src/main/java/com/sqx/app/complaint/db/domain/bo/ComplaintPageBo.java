package com.sqx.app.complaint.db.domain.bo;

import com.sqx.common.mybatis.domain.PageParam;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author chengming
 * @since 2024/10/11
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class ComplaintPageBo extends PageParam {
    /**
     * 投诉用户
     */
    private Long userId;

    /**
     * 投诉用户名称
     */
    private String userName;

    /**
     * 1用户 2群组
     */
    private Long targetType;

    /**
     * 被投诉的用户名称
     */
    private String targetUserName;

    /**
     * 被投诉的群组名称
     */
    private String targetChatRoomsName;

    /**
     * 状态1等待处理 2已处理 3已驳回
     */
    private Integer status;

    /**
     * 投诉原因
     */
    private String reason;
}
