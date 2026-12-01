package com.sqx.app.posts.controller;

import com.sqx.app.posts.db.domain.bo.PostsAddBo;
import com.sqx.app.posts.db.domain.bo.PostsCommentBo;
import com.sqx.app.posts.db.domain.bo.PostsLikeBo;
import com.sqx.app.posts.service.PostsService;
import com.sqx.common.core.domain.Result;
import com.sqx.common.shiro.app.annotation.Login;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * @author chengming
 * @since 2024/7/29
 */
@Tag(name = "用户端-朋友圈")
@RestController
@RequestMapping("app/posts")
public class AppPostsController {
    @Resource
    private PostsService postsService;

    @Login
    @Operation(summary = "发布朋友圈")
    @PostMapping("add")
    public Result add(@RequestAttribute("userId") Long userId, @RequestBody PostsAddBo postsAddBo) {
        postsAddBo.setUserId(userId);
        return postsService.add(postsAddBo);
    }

    @Operation(summary = "查看指定用户朋友圈")
    @GetMapping("userPosts")
    public Result userPosts(Long page, Long limit, Long userId) {
        return postsService.userPosts(page, limit, userId);
    }

    @Login
    @Operation(summary = "查看朋友圈")
    @GetMapping("viewPosts")
    public Result viewPosts(Long page, Long limit, @RequestAttribute("userId") Long userId) {
        return postsService.viewPosts(page, limit, userId);
    }

    @Operation(summary = "删除朋友圈")
    @GetMapping("delete")
    public Result delete(Long userId, Long postsId) {
        return postsService.delete(userId, postsId);
    }

    @Operation(summary = "点赞/取消点赞")
    @PostMapping("like")
    public Result like(@RequestBody PostsLikeBo postsLikeBo) {
        return postsService.like(postsLikeBo);
    }

    @Operation(summary = "评论")
    @PostMapping("comment")
    public Result comment(@RequestBody PostsCommentBo postsCommentBo) {
        return postsService.comment(postsCommentBo);
    }

    @Operation(summary = "删除评论")
    @GetMapping("deleteComment")
    public Result deleteComment(Long commentId) {
        return postsService.deleteComment(commentId);
    }
}
