package com.sqx.app.history.db.service.impl;


import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.app.history.db.domain.entity.ImMessageParticipants;
import com.sqx.app.history.db.mapper.ImMessageParticipantsMapper;
import com.sqx.app.history.db.mapper.ImMessagesMapper;
import com.sqx.app.history.db.service.IImMessageParticipantsService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
* @author Administrator
* @description 针对表【im_message_participants(消息参与者表)】的数据库操作Service实现
* @createDate 2024-07-25 11:20:26
*/
@Service
public class IImMessageParticipantsServiceImpl extends ServiceImpl<ImMessageParticipantsMapper, ImMessageParticipants>
    implements IImMessageParticipantsService {
}




