package com.sqx.app.posts.db.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sqx.app.posts.db.domain.vo.ImPostsCommentData;
import com.sqx.app.posts.db.domain.vo.ImPostsLikeData;
import com.sqx.domain.db.entity.ImLike;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
* @author Administrator
* @description 针对表【im_like(动态点赞表)】的数据库操作Mapper
* @createDate 2024-07-29 10:17:34
* @Entity com.sqx.domain.repository.entity.im.ImLike
*/
public interface ImLikeMapper extends BaseMapper<ImLike> {

    List<ImPostsLikeData> getPostsLikeDataList(@Param("postsId") Long postsId);

    List<ImPostsCommentData> getPostsCommentDataList(@Param("postsId") Long postsId);

    Long getUnReadNum(@Param("userId") Long userId);
}




