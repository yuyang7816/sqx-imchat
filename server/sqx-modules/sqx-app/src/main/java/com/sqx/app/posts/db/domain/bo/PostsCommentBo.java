package com.sqx.app.posts.db.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * @author chengming
 * @since 2024/7/29
 */
@Data
public class PostsCommentBo {

    @Schema(description = "用户id")
    @NotNull(message = "用户id不能为空")
    private Long userId;

    @Schema(description = "动态id")
    @NotNull(message = "请指定动态id")
    private Long postsId;

    @Schema(description = "评论内容")
    @NotBlank(message = "不能评论空白内容")
    private String content;
}
