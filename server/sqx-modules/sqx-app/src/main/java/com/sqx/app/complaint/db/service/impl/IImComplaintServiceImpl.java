package com.sqx.app.complaint.db.service.impl;


import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.app.complaint.db.mapper.ImComplaintMapper;
import com.sqx.app.complaint.db.service.IImComplaintService;
import com.sqx.app.complaint.db.domain.entity.ImComplaint;
import org.springframework.stereotype.Service;

/**
* @author Administrator
* @description 针对表【im_complaint(用户投诉表)】的数据库操作Service实现
* @createDate 2024-07-29 13:57:57
*/
@Service
public class IImComplaintServiceImpl extends ServiceImpl<ImComplaintMapper, ImComplaint>
    implements IImComplaintService {

}