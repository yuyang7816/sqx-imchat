package com.sqx.app.posts.db.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.posts.db.domain.bo.PostsPageBo;
import com.sqx.app.posts.db.domain.entity.ImPosts;
import com.sqx.app.posts.db.domain.vo.ImPostsVo;
import org.apache.ibatis.annotations.Param;

/**
* @author Administrator
* @description 针对表【im_posts(用户动态表)】的数据库操作Mapper
* @createDate 2024-07-29 09:08:24
* @Entity com.sqx.domain.repository.entity.im.ImPosts
*/
public interface ImPostsMapper extends BaseMapper<ImPosts> {

    /**
     * 浏览朋友圈
     * @param initPage
     * @param userId
     * @return
     */
    IPage<ImPosts> viewPosts(Page<ImPosts> initPage, @Param("userId") Long userId);

    IPage<ImPostsVo> pageInfo(Page<ImPosts> initPage, @Param("param") PostsPageBo postsPageBo);

    ImPostsVo info(@Param("id") Long id);

    Page<ImPosts> userPosts(Page<ImPosts> initPage, @Param("userId") Long userId);
}




