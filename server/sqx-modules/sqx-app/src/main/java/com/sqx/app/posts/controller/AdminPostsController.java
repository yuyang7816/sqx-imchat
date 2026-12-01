package com.sqx.app.posts.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.posts.db.domain.bo.PostsPageBo;
import com.sqx.app.posts.db.domain.vo.ImPostsVo;
import com.sqx.app.posts.service.PostsService;
import com.sqx.common.core.domain.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * @author chengming
 * @since 2024/7/29
 */
@Tag(name = "管理端-朋友圈")
@RestController
@RequestMapping("admin/posts")
public class AdminPostsController {
    @Resource
    private PostsService postsService;

    @Operation(summary = "列表")
    @GetMapping("page")
    public Result<IPage<ImPostsVo>> page(Long page, Long limit, PostsPageBo postsPageBo) {
        return postsService.pageInfo(page, limit, postsPageBo);
    }

    @Operation(summary = "信息")
    @GetMapping("info")
    public Result<?> info(Long id) {
        return postsService.info(id);
    }

    @Operation(summary = "删除朋友圈")
    @GetMapping("delete")
    public Result delete(Long userId, Long postsId) {
        return postsService.delete(userId, postsId);
    }
}
