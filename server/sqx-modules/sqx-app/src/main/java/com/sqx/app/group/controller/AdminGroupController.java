package com.sqx.app.group.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.group.db.domain.bo.*;
import com.sqx.app.group.db.domain.vo.GroupUserListVo;
import com.sqx.app.group.db.domain.vo.ImChatRoomsVo;
import com.sqx.app.group.service.GroupService;
import com.sqx.common.core.domain.Result;
import com.sqx.common.shiro.app.annotation.Login;
import com.sqx.common.shiro.utils.UserContextHolder;
import com.sqx.domain.db.entity.UserEntity;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author chengming
 * @since 2024/10/10
 */
@Tag(name = "管理端-群组", description = "管理端-群组")
@RestController
@RequestMapping("admin/group")
public class AdminGroupController {

    @Resource
    private GroupService groupService;

    /**
     * 列表
     */
    @Operation(summary = "列表")
    @PostMapping("page")
    public Result<IPage<ImChatRoomsVo>> page(@RequestBody GroupPageBo groupPageBo) {
        return groupService.page(groupPageBo);
    }

    /**
     * 修改群组状态
     */
    @Operation(summary = "修改群组状态")
    @PostMapping("updateStatus")
    public Result<?> updateStatus(@RequestBody GroupUpdateStatusBo groupUpdateStatusBo) {
        return groupService.updateStatus(groupUpdateStatusBo);
    }

    @Operation(summary = "获取我的群组")
    @GetMapping("getMyGroupList")
    public Result getMyGroupList(Long userId) {
        return groupService.getMyGroupList(userId);
    }

    @Login
    @Operation(summary = "群成员列表")
    @GetMapping("groupUserList")
    public Result<List<GroupUserListVo>> groupUserList(GroupUserListBo groupUserListBo) {
        List<GroupUserListVo> userEntityList = groupService.groupUserList(groupUserListBo);
        return Result.success(userEntityList);
    }

    @Operation(summary = "踢出群组")
    @PostMapping("kickOutGroup")
    public Result<Void> kickOutGroup(@RequestBody @Validated GroupKickOutBo groupKickOutBo) {
        groupService.kickOutGroup(groupKickOutBo);
        return Result.success();
    }

    @Operation(summary = "处理群聊验证")
    @PostMapping("updateGroupRequests")
    public Result updateGroupRequests(@RequestBody @Validated GroupRequestsUpdateBo groupRequestsUpdateBo) {
        return groupService.updateGroupRequests(groupRequestsUpdateBo);
    }

    @Operation(summary = "群聊验证信息列表")
    @GetMapping("groupRequestsList")
    public Result groupRequestsList(Long page, Long limit, Long groupId) {
        return groupService.groupRequestsList(page, limit, groupId);
    }
}
