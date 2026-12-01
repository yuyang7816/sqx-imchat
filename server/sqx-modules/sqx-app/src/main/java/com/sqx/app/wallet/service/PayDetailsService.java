package com.sqx.app.wallet.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.wallet.db.domain.bo.PayDetailsInfoBo;
import com.sqx.app.wallet.db.domain.bo.PayDetailsPageBo;
import com.sqx.app.wallet.db.domain.bo.PayStatisticsBo;
import com.sqx.app.wallet.db.domain.vo.PayDetailsVo;
import com.sqx.app.wallet.db.domain.vo.PayStatisticsVo;

import java.util.List;

/**
 * 用户支付详情 服务类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-20 15:56:10
 */
public interface PayDetailsService {

    IPage<PayDetailsVo> pageInfo(PayDetailsPageBo payDetailsPageBo);

    PayDetailsVo info(PayDetailsInfoBo payDetailsInfoBo);

    void delete(PayDetailsInfoBo payDetailsInfoBo);

    List<PayStatisticsVo> payStatistics(PayStatisticsBo payStatisticsBo);
}
