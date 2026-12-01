package com.sqx.app.posts.db.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sqx.domain.db.entity.ImComment;
import org.apache.ibatis.annotations.Param;

/**
* @author Administrator
* @description 针对表【im_comment(动态评论表)】的数据库操作Mapper
* @createDate 2024-07-29 10:28:36
* @Entity com.sqx.domain.repository.entity.im.ImComment
*/
public interface ImCommentMapper extends BaseMapper<ImComment> {

    Long getUnReadNum(@Param("userId") Long userId);
}




