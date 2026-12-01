package com.sqx.app.wallet.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.wallet.db.domain.bo.*;
import com.sqx.app.wallet.db.domain.vo.UserMoneyDetailsVO;
import com.sqx.app.wallet.db.entity.UserMoney;
import com.sqx.app.wallet.db.entity.UserMoneyDetails;
import com.sqx.app.withdrawal.domain.vo.WithdrawalVo;
import com.sqx.common.core.domain.Result;


/**
 * @author chengming
 * @since 2024/7/23
 */
public interface WalletService {

    Result receiveWithQRCode(ReceiveWithQrCode receiveWithQrCode);

    Result payWithQrCode(PayWithQrCodeBo payWithQrCodeBo);

    void updateWalletPassword(UpdateWalletPasswordBo updateWalletPasswordBo);

    UserMoney info(Long userId);

    IPage<UserMoneyDetails> fundDetail(FundDetailBo fundDetailBo);

    boolean checkWalletPassword(CheckWalletPasswordBo checkWalletPasswordBo);

    IPage<UserMoneyDetailsVO> userMoneyDetails(UserMoneyDetailsBO userMoneyDetailsBO);

    void updateUserMoney(UpdateUserMoneyBO updateUserMoneyBO);
}
