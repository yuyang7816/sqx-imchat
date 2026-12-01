package com.sqx.app.base.pay.business.service.impl;

import com.sqx.app.base.pay.business.service.BusinessService;
import com.sqx.app.base.pay.domain.BusinessParam;
import com.sqx.app.base.pay.enums.BusinessType;
import com.sqx.app.wallet.db.mapper.PayDetailsMapper;
import com.sqx.app.wallet.db.entity.PayDetails;
import com.sqx.common.core.exception.BizException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Objects;

/**
 * @author chengming
 * @since 2025/4/21
 */
@Slf4j
@Service
public class BusinessServiceImpl implements BusinessService {

    @Resource
    private PayDetailsMapper payDetailsMapper;

    @Override
    public void process(String orderNo, String platform, BusinessParam param) {
        log.info("支付业务处理");

        if (Objects.equals(param.getBusinessType(), BusinessType.RECHARGE.getCode())) {
            handlerRecharge(orderNo, platform, param);
        } else if (Objects.equals(param.getBusinessType(), BusinessType.VIP.getCode())) {

        } else {
            throw new BizException("不支持的业务类型");
        }
    }

    /**
     *
     * @param platform
     * @param param
     */
    private void handlerRecharge(String orderNo, String platform, BusinessParam param) {
        PayDetails payDetails = new PayDetails();
        payDetails.setUserId(param.getUserId());
        payDetails.setPlatform(Integer.valueOf(platform));
        payDetails.setOrderNo(orderNo);
        payDetails.setAmount(param.getAmount());
        payDetails.setTradeType(param.getTradeType());
        payDetails.setAmount(param.getAmount());
        payDetails.setBusinessType(param.getBusinessType());
        payDetails.setState(0);

        payDetailsMapper.insert(payDetails);
    }
}
