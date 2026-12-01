package com.sqx.app.helpCenter.helpClassify.domain.bo;

import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

import javax.validation.constraints.NotNull;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-04 10:22:53
 */
@Data
public class HelpClassifyInfoBo {

    @Schema(description = "帮助中心分类")
    @NotNull(message = "id不能为空")
    private Long helpClassifyId;

}
