package com.sqx.app.group.db.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.group.db.domain.entity.ImGroupRequests;

/**
* @author Administrator
* @description 针对表【im_group_requests(群聊验证信息)】的数据库操作Mapper
* @createDate 2024-07-29 10:43:11
* @Entity com.sqx.domain.repository.entity.im.ImGroupRequests
*/
public interface ImGroupRequestsMapper extends BaseMapper<ImGroupRequests> {

    IPage<ImGroupRequests> groupRequestsList(Page<ImGroupRequests> initPage, Long groupId);
}




