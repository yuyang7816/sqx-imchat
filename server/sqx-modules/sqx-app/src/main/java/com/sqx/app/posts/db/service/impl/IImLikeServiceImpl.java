package com.sqx.app.posts.db.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.app.posts.db.mapper.ImLikeMapper;
import com.sqx.app.posts.db.service.IImLikeService;
import com.sqx.domain.db.entity.ImLike;
import org.springframework.stereotype.Service;

/**
* @author Administrator
* @description 针对表【im_like(动态点赞表)】的数据库操作Service实现
* @createDate 2024-07-29 10:17:34
*/
@Service
public class IImLikeServiceImpl extends ServiceImpl<ImLikeMapper, ImLike>
    implements IImLikeService {

}




