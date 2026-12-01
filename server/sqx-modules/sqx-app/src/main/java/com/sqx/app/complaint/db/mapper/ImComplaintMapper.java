package com.sqx.app.complaint.db.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.complaint.db.domain.bo.ComplaintPageBo;
import com.sqx.app.complaint.db.domain.vo.ImComplaintVo;
import com.sqx.app.complaint.db.domain.entity.ImComplaint;
import org.apache.ibatis.annotations.Param;

/**
* @author Administrator
* @description 针对表【im_complaint(用户投诉表)】的数据库操作Mapper
* @createDate 2024-07-29 13:57:57
* @Entity com.sqx.domain.repository.entity.im.ImComplaint
*/
public interface ImComplaintMapper extends BaseMapper<ImComplaint> {

    IPage<ImComplaintVo> pageInfo(Page<ImComplaint> initPage, @Param("param") ComplaintPageBo complaintPageBo);
}