package com.sqx.app.wallet.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.notification.service.NotificationService;
import com.sqx.app.wallet.db.domain.bo.*;
import com.sqx.app.wallet.db.domain.vo.UserMoneyDetailsVO;
import com.sqx.app.wallet.db.entity.UserMoney;
import com.sqx.app.wallet.db.entity.UserMoneyDetails;
import com.sqx.app.wallet.db.mapper.UserMoneyDetailsDao;
import com.sqx.app.wallet.db.service.IUserMoneyService;
import com.sqx.app.wallet.enums.UserMoneyDetailsClassify;
import com.sqx.app.notification.event.NotificationMessageEvent;
import com.sqx.app.wallet.service.WalletService;
import com.sqx.app.withdrawal.domain.entity.Withdrawal;
import com.sqx.app.withdrawal.domain.vo.WithdrawalVo;
import com.sqx.common.core.domain.Result;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.core.exception.SqxException;
import com.sqx.common.core.utils.SpringContextHolder;
import com.sqx.common.mybatis.utils.PageUtil;
import com.sqx.common.shiro.utils.UserContextHolder;
import com.sqx.domain.db.entity.MessageInfo;
import com.sqx.domain.db.entity.UserEntity;
import com.sqx.domain.db.mapper.UserDao;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.codec.digest.DigestUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Objects;

/**
 * @author chengming
 * @since 2024/7/23
 */
@Slf4j
@Service
public class WalletServiceImpl implements WalletService {
    @Resource
    private IUserMoneyService userMoneyService;
    @Resource
    private UserMoneyDetailsDao userMoneyDetailsDao;
    @Resource
    private UserDao userDao;
    @Resource
    private NotificationService notificationService;

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Result receiveWithQRCode(ReceiveWithQrCode receiveWithQrCode) {
        // 用户钱包
        UserMoney userMoney = getUserMoney(receiveWithQrCode.getUserId());

        // 添加余额
        UpdateWrapper<UserMoney> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda()
                .eq(UserMoney::getUserId, receiveWithQrCode.getUserId())
                .setSql("money = money + {0}", receiveWithQrCode.getAmount());

        userMoneyService.update(new UserMoney(), updateWrapper);
        return Result.success();
    }

    private UserMoney getUserMoney(Long userId) {
        QueryWrapper<UserMoney> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(UserMoney::getUserId, userId);
        UserMoney userMoney = userMoneyService.getOne(queryWrapper);
        if (Objects.isNull(userMoney)) {
            throw new SqxException("用户钱包不存在");
        }

        return userMoney;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Result payWithQrCode(PayWithQrCodeBo payWithQrCodeBo) {
        // 用户钱包
        UserMoney userMoney = getUserMoney(payWithQrCodeBo.getUserId());

        if (!Objects.equals(userMoney.getPassword(), DigestUtils.md5Hex(payWithQrCodeBo.getPassword()))) {
            throw new BizException("钱包密码错误");
        }

        if (payWithQrCodeBo.getAmount().compareTo(userMoney.getMoney()) > 0) {
            throw new SqxException("余额不足");
        }

        // 扣除付款人余额
        decrBalance(payWithQrCodeBo.getUserId(), payWithQrCodeBo.getAmount());

        // 添加收款人余额
        incrBalance(payWithQrCodeBo.getReciprocalUserId(), payWithQrCodeBo.getAmount());

        // 记录付款人金额详情
        saveDecrUserMoneyDetails(payWithQrCodeBo);

        // 记录收款人金额详情
        saveIncrUserMoneyDetails(payWithQrCodeBo);

        // 通知收款人收到付款
        notificationMessageUser(payWithQrCodeBo.getReciprocalUserId(), payWithQrCodeBo.getAmount());

        // app弹窗通知收款人
        notificationDeviceUser(payWithQrCodeBo.getReciprocalUserId(), payWithQrCodeBo.getAmount());

        return Result.success();
    }

    private void notificationDeviceUser(Long reciprocalUserId, BigDecimal amount) {
        UserEntity userEntity = userDao.selectById(reciprocalUserId);
        if (Objects.isNull(userEntity)) {
            log.error("用户【{}】不存在, 停止通知", reciprocalUserId);
            return;
        }

        String cid = userEntity.getCid();
        if (StringUtils.isBlank(cid)) {
            log.error("用户【{}】没有配置推送cid，取消设备推送", userEntity.getUserId());
            return;
        }

        String title = "系统通知";
        String body = String.format("收到用户【%s】付款，金额: 【%s】", reciprocalUserId, amount);

        notificationService.asyncNotifyDevice(title, body, cid);
    }

    private void notificationMessageUser(Long reciprocalUserId, BigDecimal amount) {
        UserEntity userEntity = userDao.selectById(reciprocalUserId);
        if (Objects.isNull(userEntity)) {
            log.error("用户【{}】不存在, 停止通知", reciprocalUserId);
            return;
        }

        MessageInfo messageInfo = new MessageInfo();
        messageInfo.setUserId(reciprocalUserId);
        messageInfo.setTitle("系统通知");
        messageInfo.setContent(String.format("收到用户【%s】付款，金额: 【%s】", reciprocalUserId, amount));
        messageInfo.setType(1);
        messageInfo.setIsSee(2);

        notificationService.asyncNotifyMessage(messageInfo);
    }

    @Override
    public void updateWalletPassword(UpdateWalletPasswordBo updateWalletPasswordBo) {
        UpdateWrapper<UserMoney> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda()
                .eq(UserMoney::getUserId, updateWalletPasswordBo.getUserId())
                .set(UserMoney::getPassword, DigestUtils.md5Hex(updateWalletPasswordBo.getPassword()));

        userMoneyService.update(new UserMoney(), updateWrapper);
    }

    @Override
    public UserMoney info(Long userId) {
        UserMoney userMoney = getUserMoney(userId);

        return userMoney;
    }

    @Override
    public IPage<UserMoneyDetails> fundDetail(FundDetailBo fundDetailBo) {
        Page<UserMoneyDetails> initPage = PageUtil.initPage(fundDetailBo.getPage(), fundDetailBo.getLimit());

        QueryWrapper<UserMoneyDetails> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(Objects.nonNull(fundDetailBo.getUserId()), UserMoneyDetails::getUserId, fundDetailBo.getUserId())
                .eq(Objects.nonNull(fundDetailBo.getClassify()), UserMoneyDetails::getClassify, fundDetailBo.getClassify())
                .eq(Objects.nonNull(fundDetailBo.getType()), UserMoneyDetails::getType, fundDetailBo.getType())
                .eq(Objects.nonNull(fundDetailBo.getState()), UserMoneyDetails::getState, fundDetailBo.getState())
                .between(Objects.nonNull(fundDetailBo.getStartTime()) && Objects.nonNull(fundDetailBo.getEndTime()), UserMoneyDetails::getCreateTime, fundDetailBo.getStartTime(), fundDetailBo.getEndTime())
                .orderByDesc(UserMoneyDetails::getId);

        Page<UserMoneyDetails> userMoneyDetailsPage = userMoneyDetailsDao.selectPage(initPage, queryWrapper);
        return userMoneyDetailsPage;
    }

    @Override
    public boolean checkWalletPassword(CheckWalletPasswordBo checkWalletPasswordBo) {
        QueryWrapper<UserMoney> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(UserMoney::getUserId, UserContextHolder.getAppUserId());
        UserMoney userMoney = userMoneyService.getOne(queryWrapper);
        if (Objects.isNull(userMoney)) {
            throw new BizException("用户钱包不存在");
        }

        return Objects.equals(userMoney.getPassword(), DigestUtils.md5Hex(checkWalletPasswordBo.getPassword()));
    }

    @Override
    public IPage<UserMoneyDetailsVO> userMoneyDetails(UserMoneyDetailsBO userMoneyDetailsBO) {
        Page<UserMoneyDetails> initPage = PageUtil.initPage(userMoneyDetailsBO.getPage(), userMoneyDetailsBO.getLimit());

        IPage<UserMoneyDetailsVO>  voiPage = userMoneyDetailsDao.userMoneyDetails(initPage, userMoneyDetailsBO);
        return voiPage;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void updateUserMoney(UpdateUserMoneyBO updateUserMoneyBO) {
        if (Objects.equals("incr", updateUserMoneyBO.getOpt())) {
            incrBalance(updateUserMoneyBO.getUserId(), updateUserMoneyBO.getAmount());

            UserMoneyDetails userMoneyDetails = new UserMoneyDetails();
            userMoneyDetails.setUserId(updateUserMoneyBO.getUserId());
            userMoneyDetails.setTitle("系统增加余额");
            userMoneyDetails.setClassify(UserMoneyDetailsClassify.PROCEEDS.getCode());
            userMoneyDetails.setMoney(updateUserMoneyBO.getAmount());
            userMoneyDetails.setType(1);
            userMoneyDetails.setState(2);
            userMoneyDetails.setContent(String.format("系统增加余额【%s】元", updateUserMoneyBO.getAmount()));
            userMoneyDetailsDao.insert(userMoneyDetails);
            return;
        }

        if (Objects.equals("decr", updateUserMoneyBO.getOpt())) {
            decrBalance(updateUserMoneyBO.getUserId(), updateUserMoneyBO.getAmount());

            UserMoneyDetails userMoneyDetails = new UserMoneyDetails();
            userMoneyDetails.setUserId(updateUserMoneyBO.getUserId());
            userMoneyDetails.setTitle("系统扣除余额");
            userMoneyDetails.setClassify(UserMoneyDetailsClassify.PAYMENT.getCode());
            userMoneyDetails.setMoney(updateUserMoneyBO.getAmount());
            userMoneyDetails.setType(2);
            userMoneyDetails.setState(2);
            userMoneyDetails.setContent(String.format("系统扣除余额【%s】元", updateUserMoneyBO.getAmount()));
            userMoneyDetailsDao.insert(userMoneyDetails);
            return;
        }
    }

    private void saveIncrUserMoneyDetails(PayWithQrCodeBo payWithQrCodeBo) {
        UserMoneyDetails userMoneyDetails = new UserMoneyDetails();
        userMoneyDetails.setUserId(payWithQrCodeBo.getReciprocalUserId());
        userMoneyDetails.setTitle("二维码收款");
        userMoneyDetails.setClassify(UserMoneyDetailsClassify.PROCEEDS.getCode());
        userMoneyDetails.setMoney(payWithQrCodeBo.getAmount());
        userMoneyDetails.setType(1);
        userMoneyDetails.setState(2);
        userMoneyDetails.setContent(String.format("二维码收款【%s】元", payWithQrCodeBo.getAmount()));
        userMoneyDetailsDao.insert(userMoneyDetails);
    }

    private void saveDecrUserMoneyDetails(PayWithQrCodeBo payWithQrCodeBo) {
        UserMoneyDetails userMoneyDetails = new UserMoneyDetails();
        userMoneyDetails.setUserId(payWithQrCodeBo.getUserId());
        userMoneyDetails.setTitle("二维码付款");
        userMoneyDetails.setClassify(UserMoneyDetailsClassify.PAYMENT.getCode());
        userMoneyDetails.setMoney(payWithQrCodeBo.getAmount());
        userMoneyDetails.setType(2);
        userMoneyDetails.setState(2);
        userMoneyDetails.setContent(String.format("二维码付款【%s】元", payWithQrCodeBo.getAmount()));
        userMoneyDetailsDao.insert(userMoneyDetails);
    }

    @Transactional(rollbackFor = Exception.class)
    public void incrBalance(Long userId, BigDecimal amount) {
        UpdateWrapper<UserMoney> moneyUpdateWrapper = new UpdateWrapper<>();
        moneyUpdateWrapper.lambda()
                .eq(UserMoney::getUserId, userId)
                .setSql("money = money + {0}", amount);

        userMoneyService.update(new UserMoney(), moneyUpdateWrapper);
    }

    /**
     * 扣除用户钱包余额
     * @param userId 用户ID
     * @param amount 金额
     */
    @Transactional(rollbackFor = Exception.class)
    public void decrBalance(Long userId, BigDecimal amount) {
        UpdateWrapper<UserMoney> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda()
                .eq(UserMoney::getUserId, userId)
                .setSql("money = money - {0}", amount);

        userMoneyService.update(new UserMoney(), updateWrapper);
    }
}
