package com.sqx.app.wallet.db.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.app.wallet.db.entity.UserMoney;
import com.sqx.app.wallet.db.mapper.UserMoneyDao;
import com.sqx.app.wallet.db.service.IUserMoneyService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class IUserMoneyServiceImpl extends ServiceImpl<UserMoneyDao, UserMoney> implements IUserMoneyService {

}
