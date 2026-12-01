package com.sqx.app.friend.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.friend.db.domain.bo.FriendSearchBo;
import com.sqx.app.friend.db.domain.bo.GroupFriendListBo;
import com.sqx.app.friend.db.domain.bo.IndexSearchBo;
import com.sqx.app.friend.db.domain.bo.UpdateRemarkBo;
import com.sqx.app.friend.db.domain.vo.FriendListVo;
import com.sqx.app.friend.db.domain.vo.GroupFriendVo;
import com.sqx.app.friend.db.domain.vo.IndexSearchVo;
import com.sqx.app.friend.service.FriendService;
import com.sqx.common.core.domain.Result;
import com.sqx.common.shiro.app.annotation.Login;
import com.sqx.common.shiro.utils.UserContextHolder;
import com.sqx.domain.db.entity.UserEntity;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author chengming
 * @since 2024/7/24
 */
@Tag(name = "用户端-好友", description = "用户端-好友")
@RestController
@RequestMapping("/app/friend")
public class AppFriendController {
    @Resource
    private FriendService friendService;

    @Login
    @Operation(summary = "好友列表（分页）")
    @GetMapping("page")
    public Result<IPage<UserEntity>> friendPage(Long page, Long limit, @RequestAttribute("userId") Long userId) {
        return friendService.friendPage(page, limit, userId);
    }

    @Login
    @Operation(summary = "好友列表")
    @GetMapping("list")
    public Result<FriendListVo> friendList(@RequestAttribute("userId") Long userId, @RequestParam(required = false) String firstLetter) {
        FriendListVo friendList = friendService.friendList(userId, firstLetter);
        return Result.success(friendList);
    }

    @Login
    @Operation(summary = "删除好友(双向删除)")
    @GetMapping("delete")
    public Result delete(@RequestAttribute("userId") Long userId, Long deleteUserId) {
        return friendService.delete(userId, deleteUserId);
    }

    @Login
    @Operation(summary = "查看用户信息")
    @GetMapping("info")
    public Result info(Long userId) {
        return friendService.info(userId);
    }

    @Login
    @Operation(summary = "搜索好友")
    @PostMapping("search")
    public Result<List<UserEntity>> search(@RequestAttribute("userId") Long userId, @RequestBody FriendSearchBo friendSearchBo) {
        friendSearchBo.setUserId(userId);
        List<UserEntity> userList = friendService.search(friendSearchBo);
        return Result.success(userList);
    }

    @Login
    @Operation(summary = "修改用户备注")
    @PostMapping("updateRemark")
    public Result<List<UserEntity>> updateRemark(@RequestAttribute("userId") Long userId, @RequestBody UpdateRemarkBo updateRemarkBo) {
        updateRemarkBo.setCurrUserId(userId);
        friendService.updateRemark(updateRemarkBo);
        return Result.success();
    }

    @Login
    @Operation(summary = "首页搜索")
    @PostMapping("indexSearch")
    public Result<IndexSearchVo> indexSearch(@RequestBody IndexSearchBo indexSearchBo) {
        indexSearchBo.setUserId(UserContextHolder.getAppUserId());
        IndexSearchVo vo = friendService.indexSearch(indexSearchBo);
        return Result.success(vo);
    }

    @Login
    @Operation(summary = "群组好友列表", description = "邀请好友进群时使用，返回好友是否在群组里")
    @PostMapping("groupFriendList")
    public Result<List<GroupFriendVo>> groupFriendList(@RequestBody GroupFriendListBo groupFriendListBo) {
        groupFriendListBo.setUserId(UserContextHolder.getAppUserId());
        List<GroupFriendVo> voList = friendService.groupFriendList(groupFriendListBo);
        return Result.success(voList);
    }
}
