package com.sqx.app.history.db.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.app.history.db.domain.entity.ImMessages;
import com.sqx.app.history.db.mapper.ImMessagesMapper;
import com.sqx.app.history.db.service.IImMessagesService;
import org.springframework.stereotype.Service;

/**
* @author Administrator
* @description 针对表【im_messages(消息内容表)】的数据库操作Service实现
* @createDate 2024-07-25 11:16:39
*/
@Service
public class IImMessagesServiceImpl extends ServiceImpl<ImMessagesMapper, ImMessages>
    implements IImMessagesService {

}




