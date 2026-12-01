package com.sqx.app.helpCenter.helpClassify.domain.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-04 10:22:53
 */
@Getter
@Setter
@TableName("help_classify")
@Schema(name = "HelpClassify", description = "")
public class HelpClassify implements Serializable {

    private static final long serialVersionUID = 1L;
    @Schema(description = "帮助中心分类")
    @TableId(value = "help_classify_id", type = IdType.AUTO)
    private Long helpClassifyId;

    @Schema(description = "分类名称")
    @TableField("help_classify_name")
    private String helpClassifyName;

    @Schema(description = "排序")
    @TableField("sort")
    private Integer sort;

    @Schema(description = "上级id")
    @TableField("parent_id")
    private Long parentId;

    @Schema(description = "创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private String createTime;

}
