package com.sqx.app.helpCenter.helpWord.domain.bo;

import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

import javax.validation.constraints.NotNull;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-04 10:24:01
 */
@Data
public class HelpWordInfoBo {

    @Schema(description = "帮助文档id")
    @NotNull(message = "id不能为空")
    private Long helpWordId;

}
