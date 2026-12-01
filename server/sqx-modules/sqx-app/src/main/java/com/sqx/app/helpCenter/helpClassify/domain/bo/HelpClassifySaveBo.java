package com.sqx.app.helpCenter.helpClassify.domain.bo;

import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-04 10:22:53
 */
@Data
public class HelpClassifySaveBo {

    @Schema(description = "分类名称")
    private String helpClassifyName;

    @Schema(description = "排序")
    private Integer sort;

    @Schema(description = "上级id")
    private Long parentId;
}
