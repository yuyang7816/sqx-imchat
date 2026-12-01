package com.sqx.app.helpCenter.helpClassify.domain.bo;

import com.sqx.common.mybatis.domain.PageParam ;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-04 10:22:53
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class HelpClassifyPageBo extends PageParam {

    @Schema(description = "分类名称")
    private String helpClassifyName;

    @Schema(description = "上级id")
    private Long parentId;

}
