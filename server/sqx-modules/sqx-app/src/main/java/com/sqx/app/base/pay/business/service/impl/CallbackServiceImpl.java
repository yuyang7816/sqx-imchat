package com.sqx.app.base.pay.business.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.sqx.app.base.pay.business.service.CallbackService;
import com.sqx.app.base.pay.enums.BusinessType;
import com.sqx.app.wallet.db.entity.UserMoneyDetails;
import com.sqx.app.wallet.db.mapper.PayDetailsMapper;
import com.sqx.app.wallet.db.mapper.UserMoneyDao;
import com.sqx.app.wallet.db.mapper.UserMoneyDetailsDao;
import com.sqx.app.wallet.db.entity.PayDetails;
import com.sqx.app.wallet.enums.UserMoneyDetailsClassify;
import com.sqx.common.core.exception.BizException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * @author chengming
 * @since 2025/4/21
 *
 * 回调业务
 */
@Slf4j
@Service
public class CallbackServiceImpl implements CallbackService {

    @Resource
    private PayDetailsMapper payDetailsMapper;
    @Resource
    private UserMoneyDao userMoneyDao;
    @Resource
    private UserMoneyDetailsDao userMoneyDetailsDao;

    @Override
    public void successProcess(String orderNo, String tradeNo) {
        log.info("回调业务处理");

        PayDetails payDetails = getPayDetails(orderNo);
        if (0 != payDetails.getState()) {
            return;
        }

        if (Objects.equals(payDetails.getBusinessType(), BusinessType.RECHARGE.getCode())) {
            handlerRecharge(payDetails, tradeNo);
        } else if (Objects.equals(payDetails.getBusinessType(), BusinessType.VIP.getCode())) {

        } else {
            throw new BizException("不支持的业务类型");
        }
    }

    /**
     * 充值余额回调业务
     * @param payDetails 支付详情
     */
    @Transactional(rollbackFor = Exception.class)
    public void handlerRecharge(PayDetails payDetails, String tradeNo) {
        // 更新支付详情
        UpdateWrapper<PayDetails> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda()
                .eq(PayDetails::getOrderNo, payDetails.getOrderNo())
                .set(PayDetails::getTradeNo, tradeNo)
                .set(PayDetails::getState, payDetails.getState())
                .set(PayDetails::getPayTime, LocalDateTime.now());

        payDetailsMapper.update(new PayDetails(), updateWrapper);

        // 新增用户余额
        userMoneyDao.incr(payDetails.getUserId(), payDetails.getAmount());

        // 保存用户钱包详情
        UserMoneyDetails userMoneyDetails = new UserMoneyDetails();
        userMoneyDetails.setUserId(payDetails.getUserId());
        userMoneyDetails.setMoney(payDetails.getAmount());
        userMoneyDetails.setTitle("充值余额");
        userMoneyDetails.setContent(String.format("充值余额【%s】元", payDetails.getAmount()));
        userMoneyDetails.setClassify(UserMoneyDetailsClassify.RECHARGE.getCode());
        userMoneyDetails.setType(1);
        userMoneyDetails.setState(2);

        userMoneyDetailsDao.insert(userMoneyDetails);
    }

    private PayDetails getPayDetails(String orderNo) {
        QueryWrapper<PayDetails> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PayDetails::getOrderNo, orderNo);
        PayDetails payDetails = payDetailsMapper.selectOne(queryWrapper);
        if (Objects.isNull(payDetails)) {
            throw new BizException("支付详情不存在");
        }

        return payDetails;
    }
}
