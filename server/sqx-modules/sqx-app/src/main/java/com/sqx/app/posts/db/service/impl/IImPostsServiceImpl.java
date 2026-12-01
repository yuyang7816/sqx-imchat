package com.sqx.app.posts.db.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.app.posts.db.domain.bo.PostsPageBo;
import com.sqx.app.posts.db.domain.entity.ImPosts;
import com.sqx.app.posts.db.domain.vo.ImPostsVo;
import com.sqx.app.posts.db.mapper.ImPostsMapper;
import com.sqx.app.posts.db.service.IImPostsService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
* @author Administrator
* @description 针对表【im_posts(用户动态表)】的数据库操作Service实现
* @createDate 2024-07-29 09:08:24
*/
@Service
public class IImPostsServiceImpl extends ServiceImpl<ImPostsMapper, ImPosts>
    implements IImPostsService {

    @Resource
    private ImPostsMapper postsMapper;

    @Override
    public IPage<ImPostsVo> pageInfo(Page<ImPosts> initPage, PostsPageBo postsPageBo) {
        return postsMapper.pageInfo(initPage, postsPageBo);
    }

    @Override
    public ImPostsVo info(Long id) {
        return postsMapper.info(id);
    }
}




