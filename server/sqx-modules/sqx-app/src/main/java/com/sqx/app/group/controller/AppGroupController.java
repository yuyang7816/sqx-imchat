package com.sqx.app.group.controller;

import com.sqx.app.group.db.domain.bo.*;
import com.sqx.app.group.db.domain.entity.ImChatRooms;
import com.sqx.app.group.db.domain.vo.GroupUserListVo;
import com.sqx.app.group.service.GroupService;
import com.sqx.common.core.domain.Result;
import com.sqx.common.shiro.app.annotation.Login;
import com.sqx.common.shiro.utils.UserContextHolder;
import com.sqx.domain.db.entity.UserEntity;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author chengming
 * @since 2024/7/26
 */
@Tag(name = "用户端-群组", description = "用户端-群组")
@RestController
@RequestMapping("app/group")
public class AppGroupController {
    @Resource
    private GroupService groupService;

    @Login
    @Operation(summary = "获取我的群组")
    @GetMapping("getMyGroupList")
    public Result getMyGroupList(@RequestAttribute("userId") Long userId) {
        return groupService.getMyGroupList(userId);
    }

    @Login
    @Operation(summary = "群组信息")
    @GetMapping("info")
    public Result<ImChatRooms> info(Long groupId) {
        ImChatRooms imChatRooms = groupService.info(groupId);
        return Result.success(imChatRooms);
    }

    @Login
    @Operation(summary = "加入群组")
    @PostMapping("addGroup")
    public Result addGroup(@RequestAttribute("userId") Long userId, @RequestBody @Validated GroupAddBo groupAddBo) {
        groupAddBo.setUserId(userId);
        return groupService.addGroup(groupAddBo);
    }

    @Login
    @Operation(summary = "退出群组")
    @PostMapping("leaveGroup")
    public Result leaveGroup(@RequestAttribute("userId") Long userId, @RequestBody @Validated GroupLeaveBo groupLeaveBo) {
        groupLeaveBo.setUserId(userId);
        return groupService.leaveGroup(groupLeaveBo);
    }

    @Login
    @Operation(summary = "解散群组")
    @PostMapping("disbandGroup")
    public Result disbandGroup(@RequestAttribute("userId") Long userId, @RequestBody @Validated GroupDisbandBo groupDisbandBo) {
        groupDisbandBo.setUserId(userId);
        return groupService.disbandGroup(groupDisbandBo);
    }

    @Login
    @Operation(summary = "发起群聊")
    @PostMapping("initGroup")
    public Result initGroup(@RequestAttribute("userId") Long userId, @RequestBody @Validated GroupInitBo groupInitBo) {
        groupInitBo.setOwnerUserId(userId);
        return groupService.initGroup(groupInitBo);
    }

    @Login
    @Operation(summary = "邀请加入群聊")
    @PostMapping("inviteAddGroup")
    public Result inviteAddGroup(@RequestBody @Validated GroupInviteAddBo groupInviteAddBo) {
        groupInviteAddBo.setUserId(UserContextHolder.getAppUserId());
        return groupService.inviteAddGroup(groupInviteAddBo);
    }

    @Login
    @Operation(summary = "修改群聊信息")
    @PostMapping("update")
    public Result update(@RequestAttribute("userId") Long userId, @RequestBody @Validated GroupUpdateBo groupUpdateBo) {
        groupUpdateBo.setUserId(userId);
        return groupService.update(groupUpdateBo);
    }

    @Login
    @Operation(summary = "处理群聊验证")
    @PostMapping("updateGroupRequests")
    public Result updateGroupRequests(@RequestAttribute("userId") Long userId, @RequestBody @Validated GroupRequestsUpdateBo groupRequestsUpdateBo) {
        groupRequestsUpdateBo.setUserId(userId);
        return groupService.updateGroupRequests(groupRequestsUpdateBo);
    }

    @Operation(summary = "群聊验证信息列表")
    @GetMapping("groupRequestsList")
    public Result groupRequestsList(Long page, Long limit, Long groupId) {
        return groupService.groupRequestsList(page, limit, groupId);
    }

    @Login
    @Operation(summary = "转让群主")
    @PostMapping("changeGroupOwner")
    public Result changeGroupOwner(@RequestAttribute("userId") Long userId, @RequestBody @Validated GroupChangeOwnerBo groupChangeOwnerBo) {
        groupChangeOwnerBo.setUserId(userId);
        return groupService.changeGroupOwner(groupChangeOwnerBo);
    }

    @Login
    @Operation(summary = "群成员列表")
    @GetMapping("groupUserList")
    public Result groupUserList(GroupUserListBo groupUserListBo) {
        List<GroupUserListVo> userEntityList = groupService.groupUserList(groupUserListBo);
        return Result.success(userEntityList);
    }

    @Login
    @Operation(summary = "踢出群组")
    @PostMapping("kickOutGroup")
    public Result<Void> kickOutGroup(@RequestBody @Validated GroupKickOutBo groupKickOutBo) {
        groupKickOutBo.setUserId(UserContextHolder.getAppUserId());
        groupService.kickOutGroup(groupKickOutBo);
        return Result.success();
    }
}
