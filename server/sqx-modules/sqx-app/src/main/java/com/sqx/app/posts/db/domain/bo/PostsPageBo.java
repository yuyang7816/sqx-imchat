package com.sqx.app.posts.db.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2024/10/11
 */
@Data
public class PostsPageBo {

    /**
     * 用户id
     */
    @Schema(description = "用户id")
    private Long userId;

    /**
     * 用户名称
     */
    @Schema(description = "用户名称")
    private String userName;

    /**
     * 地理位置信息
     */
    @Schema(description = "地理位置信息")
    private String location;

    /**
     * 0仅自己可见 1仅好友 2公开
     */
    @Schema(description = "0仅自己可见 1仅好友 2公开")
    private Integer privacy;
}
