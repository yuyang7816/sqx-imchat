package com.sqx.app.posts.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.base.utils.CommaSeparatedStringToListConverter;
import com.sqx.app.posts.db.domain.bo.PostsAddBo;
import com.sqx.app.posts.db.domain.bo.PostsCommentBo;
import com.sqx.app.posts.db.domain.bo.PostsLikeBo;
import com.sqx.app.posts.db.domain.bo.PostsPageBo;
import com.sqx.app.posts.db.domain.entity.ImPosts;
import com.sqx.app.posts.db.domain.vo.ImPostsCommentData;
import com.sqx.app.posts.db.domain.vo.ImPostsLikeData;
import com.sqx.app.posts.db.domain.vo.ImPostsVo;
import com.sqx.app.posts.db.mapper.ImPostsMapper;
import com.sqx.app.posts.db.service.IImPostsService;
import com.sqx.app.posts.service.PostsService;
import com.sqx.common.core.domain.Result;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.core.exception.SqxException;
import com.sqx.common.mybatis.utils.PageUtil;
import com.sqx.domain.db.entity.ImComment;
import com.sqx.domain.db.entity.ImLike;
import com.sqx.app.posts.db.mapper.ImLikeMapper;
import com.sqx.app.posts.db.service.IImCommentService;
import com.sqx.app.posts.db.service.IImLikeService;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author chengming
 * @since 2024/7/29
 */
@Service
public class PostsServiceImpl implements PostsService {
    @Resource
    private IImPostsService postsService;
    @Resource
    private ImPostsMapper postsMapper;
    @Resource
    private IImLikeService likeService;
    @Resource
    private IImCommentService commentService;
    @Resource
    private ImLikeMapper imLikeMapper;

    @Override
    public Result add(PostsAddBo postsAddBo) {
        ImPosts imPosts = new ImPosts();
        BeanUtils.copyProperties(postsAddBo, imPosts);

        return Result.success(postsService.save(imPosts));
    }

    @Override
    public Result userPosts(Long page, Long limit, Long userId) {
        Page<ImPosts> initPage = PageUtil.initPage(page, limit);
//
//        QueryWrapper<ImPosts> queryWrapper = new QueryWrapper<>();
//        queryWrapper.lambda()
//                .eq(ImPosts::getUserId, userId)
//                .orderByDesc(ImPosts::getCreateTime);
//
//        Page<ImPosts> postsPage = postsService.page(initPage, queryWrapper);

        Page<ImPosts> postsPage = postsMapper.userPosts(initPage, userId);

        List<ImPostsVo> voList = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(postsPage.getRecords())) {
            for (ImPosts imPosts : postsPage.getRecords()) {
                ImPostsVo vo = new ImPostsVo();
                BeanUtils.copyProperties(imPosts, vo);

                if (StringUtils.isNotBlank(imPosts.getImgUrl())) {
                    List<String> imgUrlList = Arrays.stream(imPosts.getImgUrl().split(",")).collect(Collectors.toList());
                    vo.setImgUrlList(imgUrlList);
                }

                if (StringUtils.isNotBlank(imPosts.getVideoUrl())) {
                    List<String> videoUrlList = Arrays.stream(imPosts.getVideoUrl().split(",")).collect(Collectors.toList());
                    vo.setVideoUrlList(videoUrlList);
                }

                // 朋友圈点赞
                List<ImPostsLikeData> imPostsLikeDataList = getPostsLikeDataList(imPosts.getId());
                vo.setImPostsLikeDataList(imPostsLikeDataList);

                // 朋友圈评论
                List<ImPostsCommentData> imPostsCommentDataList = getPostsCommentDataList(imPosts.getId());
                vo.setImPostsCommentDataList(imPostsCommentDataList);

                voList.add(vo);
            }
        }

        IPage<ImPostsVo> voIPage = PageUtil.copyPage(postsPage, voList);
        return Result.success(voIPage);
    }

    /**
     * 获取朋友圈评论信息
     * @param postsId
     * @return
     */
    private List<ImPostsCommentData> getPostsCommentDataList(Long postsId) {
        return imLikeMapper.getPostsCommentDataList(postsId);
    }

    /**
     * 获取朋友圈点赞信息
     * @param postsId
     * @return
     */
    private List<ImPostsLikeData> getPostsLikeDataList(Long postsId) {
        return imLikeMapper.getPostsLikeDataList(postsId);
    }

    @Override
    public Result viewPosts(Long page, Long limit, Long userId) {
        Page<ImPosts> initPage = PageUtil.initPage(page, limit);

        IPage<ImPosts> postsIPage = postsMapper.viewPosts(initPage, userId);
        List<ImPostsVo> voList = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(postsIPage.getRecords())) {
            for (ImPosts imPosts : postsIPage.getRecords()) {
                ImPostsVo vo = new ImPostsVo();
                BeanUtils.copyProperties(imPosts, vo);

                if (StringUtils.isNotBlank(imPosts.getImgUrl())) {
                    List<String> imgUrlList = Arrays.stream(imPosts.getImgUrl().split(",")).collect(Collectors.toList());
                    vo.setImgUrlList(imgUrlList);
                }

                if (StringUtils.isNotBlank(imPosts.getVideoUrl())) {
                    List<String> videoUrlList = Arrays.stream(imPosts.getVideoUrl().split(",")).collect(Collectors.toList());
                    vo.setVideoUrlList(videoUrlList);
                }

                // 朋友圈点赞
                List<ImPostsLikeData> imPostsLikeDataList = getPostsLikeDataList(imPosts.getId());
                vo.setImPostsLikeDataList(imPostsLikeDataList);

                // 朋友圈评论
                List<ImPostsCommentData> imPostsCommentDataList = getPostsCommentDataList(imPosts.getId());
                vo.setImPostsCommentDataList(imPostsCommentDataList);

                // 如果是自己查看自己朋友圈修改点赞和评论为已读
                if (Objects.equals(userId, imPosts.getUserId())) {
                    // 修改朋友圈点赞为已读
                    readPostsLike(imPosts.getId());

                    // 修改朋友圈评论为已读
                    readPostsComment(imPosts.getId());
                }

                voList.add(vo);
            }
        }

        IPage<ImPostsVo> voIPage = PageUtil.copyPage(postsIPage, voList);
        return Result.success(voIPage);
    }

    private void readPostsComment(Long postId) {
        commentService.update(new ImComment(), new LambdaUpdateWrapper<ImComment>()
                .eq(ImComment::getPostId, postId)
                .set(ImComment::getReadStatus, 1)
        );
    }

    private void readPostsLike(Long postId) {
        likeService.update(new ImLike(), new LambdaUpdateWrapper<ImLike>()
                .eq(ImLike::getPostId, postId)
                .set(ImLike::getReadStatus, 1)
        );
    }

    @Override
    public Result delete(Long userId, Long postsId) {
        if (!checkPostsExist(userId, postsId)) {
            throw new SqxException("朋友圈不存在");
        }

        return Result.success(postsService.removeById(postsId));
    }

    @Override
    public Result like(PostsLikeBo postsLikeBo) {
        // 查询用户是否点赞过这个朋友圈
        QueryWrapper<ImLike> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(ImLike::getPostId, postsLikeBo.getPostsId())
                .eq(ImLike::getUserId, postsLikeBo.getUserId());
        ImLike imLike = likeService.getOne(queryWrapper);
        if (Objects.isNull(imLike)) {
            ImPosts imPosts = postsService.getById(postsLikeBo.getPostsId());
            if (Objects.isNull(imPosts)) {
                throw new BizException("朋友圈信息不存在");
            }

            ImLike saveLike = new ImLike();
            saveLike.setPostId(postsLikeBo.getPostsId());
            saveLike.setUserId(postsLikeBo.getUserId());

            // 如果是自己点赞自己朋友圈
            if (Objects.equals(postsLikeBo.getUserId(), imPosts.getUserId())) {
                saveLike.setReadStatus(1);
            } else {
                saveLike.setReadStatus(0);
            }

            likeService.save(saveLike);
        } else {
            likeService.removeById(imLike);
        }

        return Result.success();
    }

    @Override
    public Result comment(PostsCommentBo postsCommentBo) {
        ImPosts imPosts = postsService.getById(postsCommentBo.getPostsId());
        if (Objects.isNull(imPosts)) {
            throw new BizException("朋友圈信息不存在");
        }

        ImComment imComment = new ImComment();
        imComment.setPostId(postsCommentBo.getPostsId());
        imComment.setUserId(postsCommentBo.getUserId());
        imComment.setContent(postsCommentBo.getContent());

        // 如果是自己点赞自己朋友圈
        if (Objects.equals(postsCommentBo.getUserId(), imPosts.getUserId())) {
            imComment.setReadStatus(1);
        } else {
            imComment.setReadStatus(0);
        }

        return Result.success(commentService.save(imComment));
    }

    @Override
    public Result deleteComment(Long commentId) {
        commentService.removeById(commentId);

        return Result.success();
    }

    @Override
    public Result<IPage<ImPostsVo>> pageInfo(Long page, Long limit, PostsPageBo postsPageBo) {
        Page<ImPosts> initPage = PageUtil.initPage(page, limit);

        IPage<ImPostsVo> postsVoIPage = postsService.pageInfo(initPage, postsPageBo);
        if (CollectionUtils.isEmpty(postsVoIPage.getRecords())) {
            return Result.success(postsVoIPage);
        }

        for (ImPostsVo vo : postsVoIPage.getRecords()) {
            vo.setImgUrlList(CommaSeparatedStringToListConverter.convert(vo.getImgUrl()));
            vo.setVideoUrlList(CommaSeparatedStringToListConverter.convert(vo.getVideoUrl()));

            // 朋友圈点赞
            List<ImPostsLikeData> imPostsLikeDataList = getPostsLikeDataList(vo.getId());
            vo.setImPostsLikeDataList(imPostsLikeDataList);

            // 朋友圈评论
            List<ImPostsCommentData> imPostsCommentDataList = getPostsCommentDataList(vo.getId());
            vo.setImPostsCommentDataList(imPostsCommentDataList);
        }

        return Result.success(postsVoIPage);
    }

    @Override
    public Result<?> info(Long id) {
        ImPostsVo vo = postsService.info(id);
        if (Objects.isNull(vo)) {
            throw new SqxException("动态信息不存在");
        }

        vo.setImgUrlList(CommaSeparatedStringToListConverter.convert(vo.getImgUrl()));
        vo.setVideoUrlList(CommaSeparatedStringToListConverter.convert(vo.getVideoUrl()));

        return Result.success(vo);
    }

    /**
     * 校验朋友圈是否存在
     * @param userId 用户id
     * @param postsId 朋友圈id
     * @return
     */
    private boolean checkPostsExist(Long userId, Long postsId) {
        QueryWrapper<ImPosts> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(ImPosts::getUserId, userId)
                .eq(ImPosts::getId, postsId);

        long count = postsService.count(queryWrapper);
        return 0 < count;
    }
}
