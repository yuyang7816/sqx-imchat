package com.sqx.app.posts.db.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.app.posts.db.mapper.ImCommentMapper;
import com.sqx.app.posts.db.service.IImCommentService;
import com.sqx.domain.db.entity.ImComment;
import org.springframework.stereotype.Service;

/**
* @author Administrator
* @description 针对表【im_comment(动态评论表)】的数据库操作Service实现
* @createDate 2024-07-29 10:28:36
*/
@Service
public class IImCommentServiceImpl extends ServiceImpl<ImCommentMapper, ImComment>
    implements IImCommentService {

}




