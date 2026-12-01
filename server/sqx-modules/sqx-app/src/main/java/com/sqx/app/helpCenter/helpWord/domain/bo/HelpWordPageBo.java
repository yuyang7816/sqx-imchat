package com.sqx.app.helpCenter.helpWord.domain.bo;

import com.sqx.common.mybatis.domain.PageParam ;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-04 10:24:01
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class HelpWordPageBo extends PageParam {

    @Schema(description = "帮助分类id")
    private Long helpClassifyId;
}
