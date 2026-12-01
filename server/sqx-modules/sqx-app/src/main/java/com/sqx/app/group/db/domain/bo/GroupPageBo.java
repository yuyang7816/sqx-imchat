package com.sqx.app.group.db.domain.bo;

import com.sqx.common.mybatis.domain.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author chengming
 * @since 2024/10/10
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class GroupPageBo extends PageParam {
    /**
     * 聊天室名称
     */
    @Schema(description = "群组名称")
    private String name;

    /**
     * 聊天室拥有者用户id（群主）
     */
    @Schema(description = "聊天室拥有者用户id（群主）")

    private Long ownerUserId;

    /**
     * 聊天室拥有者用户名称（群主）
     */
    @Schema(description = "聊天室拥有者用户名称（群主）")
    private String ownerUserName;

    /**
     * 聊天室状态 1正常 2禁用
     */
    @Schema(description = "聊天室状态 1正常 2禁用")
    private Integer status;

    /**
     * 是否开启邀请验证 0未开启 1开启
     */
    @Schema(description = "是否开启邀请验证 0未开启 1开启")
    private Integer inviteVerify;
}
