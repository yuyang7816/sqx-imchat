package com.sqx.app.base.verifyCode.service.impl;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.sqx.app.base.enums.AppError;
import com.sqx.app.base.mail.MailService;
import com.sqx.app.base.verifyCode.constans.VerifyCodeConstant;
import com.sqx.app.base.verifyCode.service.VerifyCodeService;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.mail.utils.EmailUtil;
import com.sqx.common.redis.utils.RedisUtil;
import com.sqx.common.sms.utils.SmsUtil;
import com.sqx.domain.db.entity.VerifyCode;
import com.sqx.domain.db.service.ISysConfigService;
import com.sqx.domain.db.service.IVerifyCodeService;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.commons.lang3.RandomUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.concurrent.ThreadLocalRandom;

/**
 * 验证码 服务实现类
 *
 * @author sqx
 * @since 2025-04-22 15:31:50
 */
@Service
public class VerifyCodeServiceImpl implements VerifyCodeService {

    @Autowired
    private IVerifyCodeService iVerifyCodeService;
    @Autowired
    private ISysConfigService iSysConfigService;
    @Autowired
    private MailService mailService;

    @Override
    public Boolean verify(String phone, String code) {
        String key = VerifyCodeConstant.CACHE_KEY + phone;
        if (!RedisUtil.hasKey(key)) {
            return false;
        }

        String cacheCode = RedisUtil.getCacheObject(key);
        if (!Objects.equals(cacheCode, code)) {
            return false;
        }

        RedisUtil.deleteObject(key);

        iVerifyCodeService.update(new VerifyCode(), new LambdaUpdateWrapper<VerifyCode>()
                .eq(VerifyCode::getPhone, phone)
                .eq(VerifyCode::getCode,cacheCode)
                .set(VerifyCode::getStatus, 2)
        );

        return true;
    }

    @Override
    public VerifyCode sendPhoneCode(String phone, String bizCode) {
        String code = createRandomCode();
        String content = getContent(code, bizCode);
        SmsUtil.sendSms(phone, content);

        // 放入缓存
        if (RedisUtil.hasKey(VerifyCodeConstant.CACHE_KEY + phone)) {
            RedisUtil.deleteObject(VerifyCodeConstant.CACHE_KEY + phone);
        }

        RedisUtil.setCacheObject(VerifyCodeConstant.CACHE_KEY + phone, code, Duration.ofMinutes(10));

        // 保存验证码
        VerifyCode verifyCode = new VerifyCode();
        verifyCode.setPhone(phone);
        verifyCode.setCode(code);
        verifyCode.setStatus(1);
        verifyCode.setExpireTime(LocalDateTime.now().plusMinutes(10));
        iVerifyCodeService.save(verifyCode);
        return verifyCode;
    }

    @Override
    public VerifyCode sendMailCode(String email, String bizCode) {
        String subject = iSysConfigService.getConfigValue("sys_server_name");

        String code = createRandomCode();
        String content = getContent(code, bizCode);
        mailService.sendTextMail(email, subject, content);

        // 放入缓存
        if (RedisUtil.hasKey(VerifyCodeConstant.CACHE_KEY + email)) {
            RedisUtil.deleteObject(VerifyCodeConstant.CACHE_KEY + email);
        }

        RedisUtil.setCacheObject(VerifyCodeConstant.CACHE_KEY + email, code, Duration.ofMinutes(10));

        // 保存验证码
        VerifyCode verifyCode = new VerifyCode();
        verifyCode.setPhone(email);
        verifyCode.setCode(code);
        verifyCode.setStatus(1);
        verifyCode.setExpireTime(LocalDateTime.now().plusMinutes(10));
        iVerifyCodeService.save(verifyCode);

        return verifyCode;
    }

    /**
     * 根据业务代码获取验证码内容
     * @param bizCode
     * @return
     */
    private String getContent(String code, String bizCode) {
        String serverName = iSysConfigService.getConfigValue("sys_server_name");
        String content;

        if (Objects.equals("register", bizCode) || Objects.equals("login", bizCode)) {
            content = String.format(VerifyCodeConstant.REGISTER_CONTENT, serverName, code);
        } else if (Objects.equals("forget", bizCode)) {
            content = String.format(VerifyCodeConstant.FORGET_CONTENT, serverName, code);
        } else if (Objects.equals("bind", bizCode)) {
            content = String.format(VerifyCodeConstant.BIND_CONTENT, serverName, code);
        } else {
            throw new BizException(AppError.UNSUPPORTED_CODE);
        }

        return content;
    }

    private String createRandomCode() {
        int anInt = ThreadLocalRandom.current().nextInt(100000, 1000000);
        return String.valueOf(anInt);
    }
}
