package com.sqx.app.base.user.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.base.enums.AppError;
import com.sqx.app.base.user.domain.bo.ForgetPasswordBO;
import com.sqx.app.base.user.domain.bo.ListUserBO;
import com.sqx.app.base.user.domain.bo.UpdateUserBO;
import com.sqx.app.base.user.service.UserService;
import com.sqx.app.base.verifyCode.service.VerifyCodeService;
import com.sqx.app.friend.db.domain.entity.ImFriends;
import com.sqx.app.friend.db.service.IImFriendsService;
import com.sqx.app.wallet.db.entity.UserMoney;
import com.sqx.app.wallet.db.service.IUserMoneyService;
import com.sqx.common.core.domain.Result;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.core.exception.SqxException;
import com.sqx.common.mybatis.utils.PageUtil;
import com.sqx.common.shiro.utils.UserContextHolder;
import com.sqx.domain.db.entity.UserEntity;
import com.sqx.domain.db.service.IUserService;
import org.apache.commons.codec.digest.DigestUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;

/**
 * @author chengming
 * @since 2025/4/24
 */
@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private IUserService iUserService;
    @Autowired
    private VerifyCodeService verifyCodeService;
    @Autowired
    private IUserMoneyService iUserMoneyService;
    @Autowired
    private IImFriendsService iImFriendsService;

    @Override
    public Result<UserEntity> info(Long userId) {
        UserEntity userEntity = iUserService.getById(userId);
        if (Objects.isNull(userEntity)) {
            throw new BizException(AppError.USER_NOT_FOUND);
        }

        return Result.success(userEntity);
    }

    @Override
    public Result<Void> forgetPassword(ForgetPasswordBO forgetPasswordBO) {
        UserEntity userEntity = iUserService.getOne(new LambdaQueryWrapper<UserEntity>().eq(UserEntity::getPhone, forgetPasswordBO.getPhone()));
        if (Objects.isNull(userEntity)) {
            throw new BizException(AppError.USER_NOT_FOUND);
        }

        if (!verifyCodeService.verify(forgetPasswordBO.getPhone(), forgetPasswordBO.getCode())) {
            throw new BizException(AppError.VERIFY_CODE_ERROR);
        }

        iUserService.update(new UserEntity(), new LambdaUpdateWrapper<UserEntity>()
                .eq(UserEntity::getUserId, userEntity.getUserId())
                .set(UserEntity::getPassword, DigestUtils.md5Hex(forgetPasswordBO.getPassword()))
        );

        return Result.success();
    }

    @Override
    public Page<UserEntity> list(ListUserBO listUserBO) {
        Page<UserEntity> initPage = PageUtil.initPage(listUserBO.getPage(), listUserBO.getLimit());

        QueryWrapper<UserEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(StringUtils.isNotBlank(listUserBO.getPhone()), UserEntity::getPhone, listUserBO.getPhone())
                .eq(StringUtils.isNotBlank(listUserBO.getUsername()), UserEntity::getUserName, listUserBO.getUsername())
                .eq(Objects.nonNull(listUserBO.getStatus()), UserEntity::getStatus, listUserBO.getStatus())
                .eq(Objects.nonNull(listUserBO.getUserType()), UserEntity::getUserType, listUserBO.getUserType());

        Page<UserEntity> userEntityPage = iUserService.page(initPage, queryWrapper);

        return userEntityPage;
    }

    @Override
    public void update(UpdateUserBO updateUserBO) {
        UserEntity userEntity = new UserEntity();
        BeanUtils.copyProperties(updateUserBO, userEntity);

        iUserService.updateById(userEntity);
    }

    @Override
    public Result<UserEntity> getUserInfoByPhone(String phone) {
        QueryWrapper<UserEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().like(UserEntity::getPhone, phone);

        UserEntity userEntity = iUserService.getOne(queryWrapper);
        if (Objects.isNull(userEntity)) {
            return Result.success();
        }

        return Result.success(userEntity);
    }

    @Override
    public Result<UserEntity> findUser(String param) {
        QueryWrapper<UserEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(UserEntity::getUserId, param)
                .or()
                .eq(UserEntity::getPhone, param);

        UserEntity userEntity = iUserService.getOne(queryWrapper);
        if (Objects.isNull(userEntity)) {
            return Result.success();
        }

        // 判断是否为好友
        boolean exists = iImFriendsService.exists(new LambdaQueryWrapper<ImFriends>()
                .eq(ImFriends::getUserIdFrom, userEntity.getUserId())
                .eq(ImFriends::getUserIdTo, UserContextHolder.getAppUserId())
        );

        userEntity.setIsFriend(exists);
        return Result.success(userEntity);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(Long userId) {
        iUserService.removeById(userId);

        iUserMoneyService.remove(new LambdaQueryWrapper<UserMoney>()
                .eq(UserMoney::getUserId, userId)
        );
    }
}
