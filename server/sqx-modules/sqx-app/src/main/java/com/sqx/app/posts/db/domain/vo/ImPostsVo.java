package com.sqx.app.posts.db.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * @author chengming
 * @since 2024/8/5
 */
@Data
public class ImPostsVo implements Serializable {
    /**
     * 动态id
     */
    @Schema(description = "动态id")
    private Long id;

    /**
     * 动态所属用户id
     */
    @Schema(description = "动态所属用户id")
    private Long userId;

    /**
     * 动态所属用户名称
     */
    @Schema(description = "动态所属用户名称")
    private String userName;

    /**
     * 动态所属用户头像
     */
    @Schema(description = "动态所属用户头像")
    private String avatar;

    /**
     * 动态文本内容
     */
    @Schema(description = "动态文本内容")
    private String content;

    /**
     * 图片链接，支持多个，以逗号分隔
     */
    @Schema(description = "图片链接，支持多个，以逗号分隔")
    private String imgUrl;

    /**
     * 图片列表
     */
    @Schema(description = "图片列表")
    private List<String> imgUrlList;

    /**
     * 视频链接, 支持多个，以逗号分隔
     */
    @Schema(description = "视频链接, 支持多个，以逗号分隔")
    private String videoUrl;

    /**
     * 视频链接列表
     */
    @Schema(description = "视频链接列表")
    private List<String> videoUrlList;

    /**
     * 地理位置信息
     */
    @Schema(description = "地理位置信息")
    private String location;

    /**
     * 0仅自己可见 1仅好友 2公开
     */
    @Schema(description = "0仅自己可见 1仅好友 2公开")
    private Integer privacy;

    /**
     * 动态发布时间
     */
    @Schema(description = "动态发布时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    /**
     * 动态更新时间
     */
    @Schema(description = "动态更新时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;

    @Schema(description = "好友备注")
    private String remark;

    /**
     * 朋友圈点赞列表
     */
    @Schema(description = "朋友圈点赞列表")
    private List<ImPostsLikeData> imPostsLikeDataList;

    /**
     * 朋友圈评论列表
     */
    @Schema(description = "朋友圈评论列表")
    private List<ImPostsCommentData> imPostsCommentDataList;

    private static final long serialVersionUID = 1L;
}
