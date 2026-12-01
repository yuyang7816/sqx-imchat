package com.sqx.app.posts.db.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.io.Serializable;

/**
 * @author chengming
 * @since 2024/8/5
 */
@Data
public class PostsLikeBo implements Serializable {

    @Schema(description = "用户id")
    @NotNull(message = "用户id不能为空")
    private Long userId;

    @Schema(description = "朋友圈id")
    @NotNull(message = "朋友圈id不能为空")
    private Long postsId;
}
