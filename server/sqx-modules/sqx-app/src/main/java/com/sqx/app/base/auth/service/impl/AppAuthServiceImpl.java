package com.sqx.app.base.auth.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.sqx.app.base.auth.domain.bo.PhoneCodeLoginBO;
import com.sqx.app.base.auth.domain.bo.PhonePasswordLoginBO;
import com.sqx.app.base.auth.domain.bo.PhoneRegisterBO;
import com.sqx.app.base.auth.domain.vo.LoginVO;
import com.sqx.app.base.auth.service.AppAuthService;
import com.sqx.app.base.enums.AppError;
import com.sqx.app.base.verifyCode.service.VerifyCodeService;
import com.sqx.app.wallet.db.entity.UserMoney;
import com.sqx.app.wallet.db.mapper.UserMoneyDao;
import com.sqx.common.core.domain.Result;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.core.utils.GenUtil;
import com.sqx.common.shiro.utils.JwtUtil;
import com.sqx.domain.db.entity.UserEntity;
import com.sqx.domain.db.service.IUserService;
import org.apache.commons.codec.digest.DigestUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import sun.security.util.Password;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * @author chengming
 * @since 2025/4/22
 */
@Service
public class AppAuthServiceImpl implements AppAuthService {

    @Autowired
    private IUserService iUserService;
    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private VerifyCodeService verifyCodeService;
    @Autowired
    private UserMoneyDao userMoneyDao;

    @Override
    public Result<LoginVO> phonePasswordLogin(PhonePasswordLoginBO phonePasswordLoginBO) {
        UserEntity userEntity = getUserByPhone(phonePasswordLoginBO.getPhoneNo());
        if (Objects.isNull(userEntity)) {
            throw new BizException(AppError.PHONE_NOT_REGISTER);
        }

        if (1 != userEntity.getStatus()) {
            throw new BizException(AppError.ACCOUNT_ABNORMAL);
        }

        if (!Objects.equals(DigestUtils.md5Hex(phonePasswordLoginBO.getPassword()), userEntity.getPassword())) {
            throw new BizException(AppError.PHONE_OR_PASSWORD_ERROR);
        }

        LoginVO vo = buildLoginResult(userEntity);
        return Result.success(vo);
    }

    @Override
    public Result<LoginVO> phoneCodeLogin(PhoneCodeLoginBO phoneCodeLoginBO) {
        // 校验验证码
        if (!verifyCodeService.verify(phoneCodeLoginBO.getPhoneNo(), phoneCodeLoginBO.getVerifyCode())) {
            throw new BizException(AppError.VERIFY_CODE_ERROR);
        }

        UserEntity userEntity = getUserByPhone(phoneCodeLoginBO.getPhoneNo());
        if (Objects.isNull(userEntity)) {
            // 注册流程
            UserEntity userInfo = registerPhone(phoneCodeLoginBO.getPhoneNo(), null, phoneCodeLoginBO.getPlatform(), null, null);
            LoginVO vo = buildLoginResult(userInfo);
            return Result.success(vo);
        }

        if (1 != userEntity.getStatus()) {
            throw new BizException(AppError.ACCOUNT_ABNORMAL);
        }

        LoginVO vo = buildLoginResult(userEntity);
        return Result.success(vo);
    }

    @Override
    public Result<LoginVO> phoneRegister(PhoneRegisterBO phoneRegisterBO) {
        if (!verifyCodeService.verify(phoneRegisterBO.getPhoneNo(), phoneRegisterBO.getCode())) {
            throw new BizException(AppError.VERIFY_CODE_ERROR);
        }

        UserEntity userInfo = registerPhone(phoneRegisterBO.getPhoneNo(), phoneRegisterBO.getSysPhone(), phoneRegisterBO.getPlatform(), phoneRegisterBO.getSuperiorInvitationCode(), phoneRegisterBO.getPassword());

        LoginVO vo = buildLoginResult(userInfo);
        return Result.success(vo);
    }

    /**
     * 手机号注册
     * @param phoneNo
     * @param sysPhone
     * @param platform
     * @param superiorInvitationCode
     * @return
     */
    private UserEntity registerPhone(String phoneNo, Integer sysPhone, String platform, String superiorInvitationCode, String password) {
        UserEntity userEntity = getUserByPhone(phoneNo);
        if (Objects.nonNull(userEntity)) {
            throw new BizException(AppError.PHONE_REGISTERED);
        }

        UserEntity userInfo = new UserEntity();
        userInfo.setUserName(phoneNo);
        userInfo.setPhone(phoneNo);
        if (StringUtils.isNotBlank(password)) {
            userInfo.setPassword(DigestUtils.md5Hex(password));
        }
        userInfo.setSysPhone(sysPhone);
        userInfo.setStatus(1);
        userInfo.setPlatform(platform);
        userInfo.setUserType(0);
        userInfo.setIsVip(0);
        userInfo.setInvitationCode(GenUtil.genInviteCode(phoneNo));
        userInfo.setPlatform(platform);
        userInfo.setCreateTime(LocalDateTime.now());
//        userInfo.setSuperiorInvitationCode(superiorInvitationCode);
        iUserService.save(userInfo);

        /* 其他业务 */
        UserMoney userMoney = new UserMoney();
        userMoney.setUserId(userInfo.getUserId());
        userMoney.setMoney(BigDecimal.ZERO);
        userMoneyDao.insert(userMoney);

        return userInfo;
    }

    /**
     * 构建登录返回值
     * @param userEntity 用户信息
     * @return
     */
    private LoginVO buildLoginResult(UserEntity userEntity) {
        LoginVO vo = new LoginVO();

        //生成token
        String token = jwtUtil.generateToken(userEntity.getUserId());
        vo.setToken(token);
        vo.setExpire(jwtUtil.getExpire());
        vo.setUser(userEntity);
        return vo;
    }

    /**
     * 手机号获取用户信息
     * @param phoneNo 手机号
     * @return
     */
    private UserEntity getUserByPhone(String phoneNo) {
        QueryWrapper<UserEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(UserEntity::getPhone, phoneNo);

        return iUserService.getOne(queryWrapper);
    }
}
