package com.sqx.app.index.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.sqx.app.friend.db.mapper.ImFriendRequestsMapper;
import com.sqx.app.index.domain.bo.UserAnalysisBO;
import com.sqx.app.index.domain.vo.HomeStatisticsVO;
import com.sqx.app.index.domain.vo.UserAnalysisVO;
import com.sqx.app.index.service.IndexService;
import com.sqx.app.posts.db.mapper.ImCommentMapper;
import com.sqx.app.posts.db.mapper.ImLikeMapper;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.shiro.utils.UserContextHolder;
import com.sqx.domain.db.entity.UserEntity;
import com.sqx.domain.db.service.IUserService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.TemporalAdjusters;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/**
 * @author chengming
 * @since 2025/7/9
 */
@Service
public class IndexServiceImpl implements IndexService {

    @Resource
    private ImFriendRequestsMapper imFriendRequestsMapper;
    @Resource
    private ImLikeMapper imLikeMapper;
    @Resource
    private ImCommentMapper imCommentMapper;
    @Resource
    private IUserService iUserService;

    @Resource(name = "asyncServiceExecutor")
    private Executor asyncServiceExecutor;

    @Override
    public Long getFriendNum() {
        return imFriendRequestsMapper.getFriendNum(UserContextHolder.getAppUserId());
    }

    @Override
    public Long getPostUnReadNum() {
        // 未读点赞数
        Long unReadLikeNum = imLikeMapper.getUnReadNum(UserContextHolder.getAppUserId());

        // 未读评论数
        Long unReadCommentNum = imCommentMapper.getUnReadNum(UserContextHolder.getAppUserId());

        return unReadCommentNum + unReadLikeNum;
    }

    @Override
    public HomeStatisticsVO homeStatistics() {
        CompletableFuture<Long> countUserFuture = CompletableFuture.supplyAsync(this::countUser, asyncServiceExecutor);
        CompletableFuture<Long> countDayUserFuture = CompletableFuture.supplyAsync(this::countDayUser, asyncServiceExecutor);
        CompletableFuture<Long> countMonthUserFuture = CompletableFuture.supplyAsync(this::countMonthUser, asyncServiceExecutor);
        CompletableFuture<Long> countYearUserFuture = CompletableFuture.supplyAsync(this::countYearUser, asyncServiceExecutor);

        CompletableFuture<Void> allFuture = CompletableFuture.allOf(countUserFuture, countDayUserFuture, countMonthUserFuture, countYearUserFuture);

        try {
            allFuture.get();

            HomeStatisticsVO vo = new HomeStatisticsVO();
            vo.setUserCount(countUserFuture.get());
            vo.setDayUserCount(countDayUserFuture.get());
            vo.setMonthUserCount(countMonthUserFuture.get());
            vo.setYearUserCount(countYearUserFuture.get());

            return vo;
        } catch (ExecutionException | InterruptedException e) {
            e.printStackTrace();
            throw new BizException("查询失败");
        }
    }

    @Override
    public UserAnalysisVO userAnalysis(UserAnalysisBO userAnalysisBO) {
        // 处理时间
//        StartAndEndTime startAndEndTime = getStartAndEndTime(userAnalysisBO.getFindDate(), userAnalysisBO.getFindType());



        return null;
    }

//    private StartAndEndTime getStartAndEndTime(LocalDate findDate, String findType) {
//        if (StringUtils.isBlank(findType)) {
//            return null;
//        }
//
//        if (Objects.equals("day", findType)) {
//
//        }
//
//        if (Objects.equals("month", findType)) {
//
//        }
//
//        if (Objects.equals("year", findType)) {
//
//        }
//    }

    private Long countYearUser() {
        // 获取当前日期和时间
        LocalDateTime currentDateTime = LocalDateTime.now();
        // 获取本年的第一天
        LocalDateTime firstDayOfYear = currentDateTime
                .with(TemporalAdjusters.firstDayOfYear())
                .toLocalDate()
                .atStartOfDay();
        // 获取本年的最后一天
        LocalDateTime lastDayOfYear = currentDateTime
                .with(TemporalAdjusters.lastDayOfYear())
                .with(LocalTime.MAX);

        QueryWrapper<UserEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().between(UserEntity::getCreateTime, firstDayOfYear, lastDayOfYear);

        return iUserService.count(queryWrapper);
    }

    private Long countMonthUser() {
        // 获取当前日期和时间
        LocalDateTime currentDateTime = LocalDateTime.now();
        // 获取本月的第一天
        LocalDateTime firstDayOfMonth = currentDateTime
                .with(TemporalAdjusters.firstDayOfMonth())
                .toLocalDate()
                .atStartOfDay();
        // 获取本月的最后一天
        LocalDateTime lastDayOfMonth = currentDateTime
                .with(TemporalAdjusters.lastDayOfMonth())
                .with(LocalTime.MAX);

        QueryWrapper<UserEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().between(UserEntity::getCreateTime, firstDayOfMonth, lastDayOfMonth);

        return iUserService.count(queryWrapper);
    }

    private Long countDayUser() {
        // 获取今日起始时间
        LocalDateTime dayStartTime = LocalDateTime.of(LocalDate.now(), LocalTime.MIN);
        // 获取今日结束时间
        LocalDateTime dayEndTime = LocalDateTime.of(LocalDate.now(), LocalTime.MAX);

        QueryWrapper<UserEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().between(UserEntity::getCreateTime, dayStartTime, dayEndTime);

        return iUserService.count(queryWrapper);
    }

    private Long countUser() {
        return iUserService.count();
    }
}
