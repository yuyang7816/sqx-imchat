package com.sqx.app.wallet.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.utils.DateUtils;
import com.sqx.app.utils.StartAndEndTime;
import com.sqx.app.wallet.db.domain.bo.PayStatisticsBo;
import com.sqx.app.wallet.db.domain.vo.PayStatisticsVo;
import com.sqx.app.wallet.db.mapper.PayDetailsMapper;
import com.sqx.app.wallet.db.domain.vo.PayDetailsVo;
import com.sqx.app.wallet.db.service.IPayDetailsService;
import com.sqx.app.wallet.db.domain.bo.PayDetailsInfoBo;
import com.sqx.app.wallet.db.domain.bo.PayDetailsPageBo;
import com.sqx.app.wallet.db.entity.PayDetails;
import com.sqx.app.wallet.service.PayDetailsService;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.mybatis.utils.PageUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * 用户支付详情 服务实现类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-20 15:56:10
 */
@Service
public class PayDetailsServiceImpl implements PayDetailsService {

    @Resource
    private IPayDetailsService iPayDetailsService;
    @Resource
    private PayDetailsMapper payDetailsMapper;

    @Override
    public IPage<PayDetailsVo> pageInfo(PayDetailsPageBo payDetailsPageBo) {
        Page<PayDetails> initPage = PageUtil.initPage(payDetailsPageBo.getPage(), payDetailsPageBo.getLimit());

        IPage<PayDetailsVo> voIPage = payDetailsMapper.pageInfo(initPage, payDetailsPageBo);
        return voIPage;
    }

    @Override
    public PayDetailsVo info(PayDetailsInfoBo payDetailsInfoBo) {
        PayDetails payDetails = iPayDetailsService.getById(payDetailsInfoBo.getId());
        if (Objects.isNull(payDetails)) {
            throw new BizException("信息不存在");
        }

        PayDetailsVo vo = new PayDetailsVo();
        BeanUtils.copyProperties(payDetails, vo);
        return vo;
    }

    @Override
    public void delete(PayDetailsInfoBo payDetailsInfoBo) {
        iPayDetailsService.removeById(payDetailsInfoBo.getId());
    }

    @Override
    public List<PayStatisticsVo> payStatistics(PayStatisticsBo payStatisticsBo) {
        // 获取起始时间
        StartAndEndTime startAndEndTime = DateUtils.getStartAndEndTime(payStatisticsBo.getFindDate(), payStatisticsBo.getFindType());

        // 统计金额
        // 微信APP
        BigDecimal wxAppAmount = payDetailsMapper.sumAmount(1, "APP", startAndEndTime.getStartTime(), startAndEndTime.getEndTime());
        // 微信H5
        BigDecimal wxH5Amount = payDetailsMapper.sumAmount(1, "H5", startAndEndTime.getStartTime(), startAndEndTime.getEndTime());

        // 支付宝APP
        BigDecimal aliAppAmount = payDetailsMapper.sumAmount(2, "APP", startAndEndTime.getStartTime(), startAndEndTime.getEndTime());
        // 支付宝H5
        BigDecimal aliH5Amount = payDetailsMapper.sumAmount(2, "H5", startAndEndTime.getStartTime(), startAndEndTime.getEndTime());

        List<PayStatisticsVo> voList = new ArrayList<>();

        PayStatisticsVo wxAppVo = new PayStatisticsVo();
        wxAppVo.setName("微信APP金额");
        wxAppVo.setAmount(wxAppAmount);
        voList.add(wxAppVo);

        PayStatisticsVo wxH5Vo = new PayStatisticsVo();
        wxH5Vo.setName("微信H5金额");
        wxH5Vo.setAmount(wxH5Amount);
        voList.add(wxH5Vo);

        PayStatisticsVo aliAppVo = new PayStatisticsVo();
        aliAppVo.setName("支付宝APP金额");
        aliAppVo.setAmount(aliAppAmount);
        voList.add(aliAppVo);

        PayStatisticsVo aliH5Vo = new PayStatisticsVo();
        aliH5Vo.setName("支付宝H5金额");
        aliH5Vo.setAmount(aliH5Amount);
        voList.add(aliH5Vo);

        return voList;
    }
}
