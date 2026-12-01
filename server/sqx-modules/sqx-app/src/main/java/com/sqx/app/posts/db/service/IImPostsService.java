package com.sqx.app.posts.db.service;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.app.posts.db.domain.bo.PostsPageBo;
import com.sqx.app.posts.db.domain.entity.ImPosts;
import com.sqx.app.posts.db.domain.vo.ImPostsVo;

/**
 * @author chengming
 * @since 2024/7/29
 */
public interface IImPostsService extends IService<ImPosts> {

    IPage<ImPostsVo> pageInfo(Page<ImPosts> initPage, PostsPageBo postsPageBo);

    ImPostsVo info(Long id);
}
