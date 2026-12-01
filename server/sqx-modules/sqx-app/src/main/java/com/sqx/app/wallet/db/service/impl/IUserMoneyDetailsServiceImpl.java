package com.sqx.app.wallet.db.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.app.wallet.db.entity.UserMoneyDetails;
import com.sqx.app.wallet.db.mapper.UserMoneyDetailsDao;
import com.sqx.app.wallet.db.service.IUserMoneyDetailsService;
import org.springframework.stereotype.Service;

@Service
public class IUserMoneyDetailsServiceImpl extends ServiceImpl<UserMoneyDetailsDao, UserMoneyDetails> implements IUserMoneyDetailsService {

}
