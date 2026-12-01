package com.sqx.app.index.service;

import com.sqx.app.index.domain.bo.UserAnalysisBO;
import com.sqx.app.index.domain.vo.HomeStatisticsVO;
import com.sqx.app.index.domain.vo.UserAnalysisVO;

/**
 * @author chengming
 * @since 2025/7/9
 */
public interface IndexService {
    Long getFriendNum();

    Long getPostUnReadNum();

    HomeStatisticsVO homeStatistics();

    UserAnalysisVO userAnalysis(UserAnalysisBO userAnalysisBO);
}
