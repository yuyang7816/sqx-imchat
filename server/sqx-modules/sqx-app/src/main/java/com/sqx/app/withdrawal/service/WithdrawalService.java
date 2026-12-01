package com.sqx.app.withdrawal.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.withdrawal.domain.bo.*;
import com.sqx.app.withdrawal.domain.vo.WithdrawalStatisticsVo;
import com.sqx.app.withdrawal.domain.vo.WithdrawalVo;

/**
 *  服务类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-20 14:34:30
 */
public interface WithdrawalService {

    void saveInfo(WithdrawalSaveBo withdrawalSaveBo);

    IPage<WithdrawalVo> pageInfo(WithdrawalPageBo withdrawalPageBo);

    WithdrawalVo info(WithdrawalInfoBo withdrawalInfoBo);

    void updateInfo(WithdrawalUpdateBo withdrawalUpdateBo);

    void delete(WithdrawalInfoBo withdrawalInfoBo);

    void confirm(WithdrawalConfirmBo withdrawalConfirmBo);

    WithdrawalStatisticsVo statistics(WithdrawalStatisticsBo withdrawalStatisticsBo);
}
