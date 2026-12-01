package com.sqx.app.helpCenter.helpWord.domain.entity;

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
 * @since 2025-07-04 10:24:01
 */
@Getter
@Setter
@TableName("help_word")
@Schema(name = "HelpWord", description = "")
public class HelpWord implements Serializable {

    private static final long serialVersionUID = 1L;
    @Schema(description = "帮助文档id")
    @TableId(value = "help_word_id", type = IdType.AUTO)
    private Long helpWordId;

    @Schema(description = "帮助标题")
    @TableField("help_word_title")
    private String helpWordTitle;

    @Schema(description = "帮助文档内容")
    @TableField("help_word_content")
    private String helpWordContent;

    @Schema(description = "帮助分类id")
    @TableField("help_classify_id")
    private Long helpClassifyId;

    @Schema(description = "排序")
    @TableField("sort")
    private Integer sort;

    @Schema(description = "创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private String createTime;

}
