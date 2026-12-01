package com.sqx.app.posts.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.posts.db.domain.bo.PostsAddBo;
import com.sqx.app.posts.db.domain.bo.PostsCommentBo;
import com.sqx.app.posts.db.domain.bo.PostsLikeBo;
import com.sqx.app.posts.db.domain.bo.PostsPageBo;
import com.sqx.app.posts.db.domain.vo.ImPostsVo;
import com.sqx.common.core.domain.Result;
/**
 * @author chengming
 * @since 2024/7/29
 */
public interface PostsService {
    Result add(PostsAddBo postsAddBo);

    Result userPosts(Long page, Long limit, Long userId);

    Result viewPosts(Long page, Long limit, Long userId);

    Result delete(Long userId, Long postsId);

    Result like(PostsLikeBo postsLikeBo);

    Result comment(PostsCommentBo postsCommentBo);

    Result deleteComment(Long commentId);

    Result<IPage<ImPostsVo>> pageInfo(Long page, Long limit, PostsPageBo postsPageBo);

    Result<?> info(Long id);
}
