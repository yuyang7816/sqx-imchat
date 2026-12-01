package com.sqx.app.helpCenter.helpWord.domain.bo;

import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-04 10:24:01
 */
@Data
public class HelpWordUpdateBo {

    @Schema(description = "帮助文档id")
    private Long helpWordId;

    @Schema(description = "帮助标题")
    private String helpWordTitle;

    @Schema(description = "帮助文档内容")
    private String helpWordContent;

    @Schema(description = "帮助分类id")
    private Long helpClassifyId;

    @Schema(description = "排序")
    private Integer sort;
}
