package com.sqx.app.posts.db.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2024/7/29
 */
@Data
public class PostsAddBo {

    @Schema(description = "用户id")
    private Long userId;

    @Schema(description = "内容")
    private String content;

    @Schema(description = "图片链接，支持多个，以逗号分隔")
    private String imgUrl;

    @Schema(description = "视频链接, 支持多个，以逗号分隔")
    private String videoUrl;

    @Schema(description = "地理位置信息")
    private String location;

    @Schema(description = "0仅自己可见 1仅好友 2公开")
    private Integer privacy;
}
