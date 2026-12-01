package com.sqx.domain.db.service.impl;


import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.domain.db.entity.UserEntity;
import com.sqx.domain.db.mapper.UserDao;
import com.sqx.domain.db.service.IUserService;
import org.springframework.stereotype.Service;


/**
 * 用户
 *
 * @author fang
 * @date 2021/2/27
 */

@Service
public class IUserServiceImpl extends ServiceImpl<UserDao, UserEntity> implements IUserService {

}
