package com.sqx.app.complaint.service.impl;

import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.complaint.db.domain.bo.ComplaintPageBo;
import com.sqx.app.complaint.db.domain.bo.ComplaintSaveBo;
import com.sqx.app.complaint.db.domain.bo.ComplaintUpdateBo;
import com.sqx.app.complaint.db.domain.vo.ImComplaintVo;
import com.sqx.app.complaint.enums.ComplaintStatus;
import com.sqx.app.complaint.service.ComplaintService;
import com.sqx.common.core.domain.Result;
import com.sqx.common.mybatis.utils.PageUtil;
import com.sqx.app.group.db.domain.entity.ImChatRooms;
import com.sqx.app.complaint.db.domain.entity.ImComplaint;
import com.sqx.domain.db.entity.UserEntity;
import com.sqx.app.complaint.db.mapper.ImComplaintMapper;
import com.sqx.app.group.db.service.IImChatRoomsService;
import com.sqx.app.complaint.db.service.IImComplaintService;
import com.sqx.domain.db.service.IUserService;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Objects;

/**
 * @author chengming
 * @since 2024/7/29
 */
@Service
public class ComplaintServiceImpl implements ComplaintService {
    @Resource
    private IImComplaintService iImComplaintService;
    @Resource
    private ImComplaintMapper complaintMapper;
    @Resource
    private IUserService userService;
    @Resource
    private IImChatRoomsService chatRoomsService;

    @Override
    public Result save(ComplaintSaveBo complaintSaveBo) {
        ImComplaint imComplaint = new ImComplaint();
        BeanUtils.copyProperties(complaintSaveBo, imComplaint);
        imComplaint.setStatus(ComplaintStatus.WAIT.code());

        return Result.success(iImComplaintService.save(imComplaint));
    }

    @Override
    public Result<IPage<ImComplaintVo>> page(ComplaintPageBo complaintPageBo) {
        Page<ImComplaint> initPage = PageUtil.initPage(complaintPageBo.getPage(), complaintPageBo.getLimit());

        IPage<ImComplaintVo> complaintPage = complaintMapper.pageInfo(initPage, complaintPageBo);
        if (CollectionUtils.isEmpty(complaintPage.getRecords())) {
            return Result.success(complaintPage);
        }

        for (ImComplaintVo vo : complaintPage.getRecords()) {
            // 用户信息
            UserEntity userEntity = userService.getById(vo.getUserId());
            if (Objects.nonNull(userEntity) && StringUtils.isNotBlank(userEntity.getUserName())) {
                vo.setUserName(userEntity.getUserName());
            }

            if (Objects.equals(vo.getTargetType(), 1L)) {
                // 被投诉的是用户
                UserEntity targetUser = userService.getById(vo.getTargetId());
                if (Objects.nonNull(targetUser) && StringUtils.isNotBlank(targetUser.getUserName())) {
                    vo.setTargetName(targetUser.getUserName());
                }
            }

            if (Objects.equals(vo.getTargetType(), 2L)) {
                // 被投诉的是群组
                ImChatRooms chatRooms = chatRoomsService.getById(vo.getTargetId());
                if (Objects.nonNull(chatRooms) && StringUtils.isNotBlank(chatRooms.getName())) {
                    vo.setTargetName(chatRooms.getName());
                }
            }
        }

        return Result.success(complaintPage);
    }

    @Override
    public Result updateComplaint(ComplaintUpdateBo complaintUpdateBo) {
        UpdateWrapper<ImComplaint> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda()
                .eq(ImComplaint::getId, complaintUpdateBo.getId())
                .set(ImComplaint::getStatus, complaintUpdateBo.getStatus())
                .set(StringUtils.isNotBlank(complaintUpdateBo.getFeedback()), ImComplaint::getFeedback, complaintUpdateBo.getFeedback());

        iImComplaintService.update(new ImComplaint(), updateWrapper);

        // 封禁群组/用户
        if (Objects.equals(ComplaintStatus.BLOCK.code(), complaintUpdateBo.getStatus())) {
            if (1 == complaintUpdateBo.getTargetType()) {
                // 封禁用户
                blockUser(complaintUpdateBo.getTargetId());
            }

            if (2 == complaintUpdateBo.getTargetType()) {
                // 封禁群组
                blockGroup(complaintUpdateBo.getTargetId());
            }
        }

        return Result.success();
    }

    /**
     * 封禁群组
     * @param groupId
     */
    private void blockGroup(Long groupId) {
        UpdateWrapper<ImChatRooms> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda()
                .eq(ImChatRooms::getId, groupId)
                .set(ImChatRooms::getStatus, 2);

        chatRoomsService.update(new ImChatRooms(), updateWrapper);
    }

    /**
     * 封禁用户
     * @param userId
     */
    private void blockUser(Long userId) {
        UpdateWrapper<UserEntity> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda()
                .eq(UserEntity::getUserId, userId)
                .set(UserEntity::getStatus, 2);

        userService.update(new UserEntity(), updateWrapper);
    }
}
