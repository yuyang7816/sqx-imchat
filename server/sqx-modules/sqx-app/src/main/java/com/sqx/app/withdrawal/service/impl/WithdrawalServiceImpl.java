package com.sqx.app.withdrawal.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.base.utils.SysConfigUtil;
import com.sqx.app.utils.StartAndEndTime;
import com.sqx.app.utils.DateUtils;
import com.sqx.app.wallet.db.entity.UserMoney;
import com.sqx.app.wallet.db.entity.UserMoneyDetails;
import com.sqx.app.wallet.db.mapper.UserMoneyDao;
import com.sqx.app.wallet.db.mapper.UserMoneyDetailsDao;
import com.sqx.app.wallet.enums.UserMoneyDetailsClassify;
import com.sqx.app.withdrawal.db.mapper.WithdrawalMapper;
import com.sqx.app.withdrawal.db.service.IWithdrawalAccountService;
import com.sqx.app.withdrawal.domain.bo.*;
import com.sqx.app.withdrawal.domain.entity.WithdrawalAccount;
import com.sqx.app.withdrawal.domain.vo.WithdrawalStatisticsVo;
import com.sqx.app.withdrawal.domain.vo.WithdrawalVo;
import com.sqx.app.withdrawal.db.service.IWithdrawalService;
import com.sqx.app.withdrawal.domain.entity.Withdrawal;
import com.sqx.app.withdrawal.service.WithdrawalService;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.mybatis.utils.PageUtil;
import com.sqx.common.shiro.utils.UserContextHolder;
import org.apache.commons.codec.digest.DigestUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Objects;

/**
 * 服务实现类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-20 14:34:30
 */
@Service
public class WithdrawalServiceImpl implements WithdrawalService {

    @Resource
    private IWithdrawalService iWithdrawalService;
    @Resource
    private UserMoneyDao userMoneyDao;
    @Resource
    private UserMoneyDetailsDao userMoneyDetailsDao;
    @Resource
    private WithdrawalMapper withdrawalMapper;
    @Resource
    private IWithdrawalAccountService iWithdrawalAccountService;

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void saveInfo(WithdrawalSaveBo withdrawalSaveBo) {
        if (!checkPassword(UserContextHolder.getAppUserId(), withdrawalSaveBo.getPassword())) {
            throw new BizException("钱包密码不正确");
        }

        Withdrawal withdrawal = new Withdrawal();
        BeanUtils.copyProperties(withdrawalSaveBo, withdrawal);
        withdrawal.setState(0);
        withdrawal.setUserId(UserContextHolder.getAppUserId());

        // 计算手续费
        String serviceFeeRate = SysConfigUtil.getConfigValue("service_fee_rate");
        BigDecimal serviceFee = withdrawalSaveBo.getAmount().multiply(new BigDecimal(serviceFeeRate));
        withdrawal.setServiceFee(serviceFee);

        // 实际到账金额
        BigDecimal outAmount = withdrawal.getAmount().subtract(serviceFee);
        withdrawal.setOutAmount(outAmount);

        // 提现账号信息
        WithdrawalAccount withdrawalAccount = getWithdrawalAcount(UserContextHolder.getAppUserId(), withdrawalSaveBo.getType());
        withdrawal.setAccountName(withdrawalAccount.getAccountName());
        withdrawal.setAccountNumber(withdrawalAccount.getAccountNumber());

        iWithdrawalService.save(withdrawal);

        // 扣除用户钱包金额
        decrUserMoney(withdrawal.getUserId(), withdrawal.getAmount());

        // 记录用户钱包记录
        saveUserMoneyDetails(withdrawal.getAmount());
    }

    private WithdrawalAccount getWithdrawalAcount(Long appUserId, Integer type) {
        QueryWrapper<WithdrawalAccount> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(WithdrawalAccount::getUserId, appUserId)
                .eq(WithdrawalAccount::getType, type);

        WithdrawalAccount withdrawalAccount = iWithdrawalAccountService.getOne(queryWrapper);
        if (Objects.isNull(withdrawalAccount)) {
            throw new BizException("提现账户不存在");
        }

        return withdrawalAccount;
    }

    private boolean checkPassword(Long userId, String password) {
        QueryWrapper<UserMoney> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(UserMoney::getUserId, userId)
                .eq(UserMoney::getPassword, DigestUtils.md5Hex(password));

        return userMoneyDao.exists(queryWrapper);
    }

    @Override
    public IPage<WithdrawalVo> pageInfo(WithdrawalPageBo withdrawalPageBo) {
        Page<Withdrawal> initPage = PageUtil.initPage(withdrawalPageBo.getPage(), withdrawalPageBo.getLimit());

        if (Objects.isNull(withdrawalPageBo.getUserId())) {
            withdrawalPageBo.setUserId(UserContextHolder.getAppUserId());
        }

        IPage<WithdrawalVo> voIPage = withdrawalMapper.pageInfo(initPage, withdrawalPageBo);
        return voIPage;
    }

    @Override
    public WithdrawalVo info(WithdrawalInfoBo withdrawalInfoBo) {
        Withdrawal withdrawal = iWithdrawalService.getById(withdrawalInfoBo.getId());
        if (Objects.isNull(withdrawal)) {
            throw new BizException("信息不存在");
        }

        WithdrawalVo vo = new WithdrawalVo();
        BeanUtils.copyProperties(withdrawal, vo);
        return vo;
    }

    @Override
    public void updateInfo(WithdrawalUpdateBo withdrawalUpdateBo) {
        Withdrawal withdrawal = new Withdrawal();
        BeanUtils.copyProperties(withdrawalUpdateBo, withdrawal);

        iWithdrawalService.updateById(withdrawal);
    }

    @Override
    public void delete(WithdrawalInfoBo withdrawalInfoBo) {
        iWithdrawalService.removeById(withdrawalInfoBo.getId());
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void confirm(WithdrawalConfirmBo withdrawalConfirmBo) {
        Withdrawal withdrawal = iWithdrawalService.getById(withdrawalConfirmBo.getId());
        if (Objects.isNull(withdrawal)) {
            throw new BizException("用户提现申请不存在");
        }

        if (-1 == withdrawalConfirmBo.getState()) {
            // 拒绝提现
            // 1. 更新提现记录状态
            UpdateWrapper<Withdrawal> updateWrapper = new UpdateWrapper<>();
            updateWrapper.lambda()
                    .eq(Withdrawal::getId, withdrawalConfirmBo.getId())
                    .set(Withdrawal::getState, -1)
                    .set(Withdrawal::getRefund, withdrawalConfirmBo.getRefund());

            iWithdrawalService.update(updateWrapper);

            // 2. 提现余额退回
            userMoneyDao.incr(withdrawal.getUserId(), withdrawal.getAmount());
        }

        if (1 == withdrawalConfirmBo.getState()) {
            // 更改转账记录
            updateWithdrawal(withdrawalConfirmBo.getId());
        }
    }

    @Override
    public WithdrawalStatisticsVo statistics(WithdrawalStatisticsBo withdrawalStatisticsBo) {
        // 获取起始时间
        StartAndEndTime startAndEndTime = DateUtils.getStartAndEndTime(withdrawalStatisticsBo.getFindDate(), withdrawalStatisticsBo.getFindType());
        if (Objects.isNull(startAndEndTime)) {
            throw new BizException("请检查日期参数");
        }

        // 累计提现金额
        BigDecimal totalAmount = withdrawalMapper.totalAmount(startAndEndTime.getStartTime(), startAndEndTime.getEndTime());

        // 累计提现次数
        long total = getTotal(startAndEndTime.getStartTime(), startAndEndTime.getEndTime());

        // 待转帐次数
        long waitTotal = getWaitTotal(startAndEndTime);

        WithdrawalStatisticsVo vo = new WithdrawalStatisticsVo();
        vo.setTotalAmount(totalAmount);
        vo.setTotal(total);
        vo.setWaitTotal(waitTotal);
        return vo;
    }

    private long getWaitTotal(StartAndEndTime startAndEndTime) {
        QueryWrapper<Withdrawal> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(Withdrawal::getState, 0)
                .between(Withdrawal::getCreateTime, startAndEndTime.getStartTime(), startAndEndTime.getEndTime());

        return iWithdrawalService.count(queryWrapper);
    }

    private long getTotal(LocalDateTime startTime, LocalDateTime endTime) {
        QueryWrapper<Withdrawal> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .between(Withdrawal::getCreateTime, startTime, endTime);

        return iWithdrawalService.count(queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    public void updateWithdrawal(Long withdrawalId) {
        UpdateWrapper<Withdrawal> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda()
                .eq(Withdrawal::getId, withdrawalId)
                .set(Withdrawal::getState, 1)
                .set(Withdrawal::getOutTime, LocalDateTime.now());

        iWithdrawalService.update(new Withdrawal(), updateWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    public void saveUserMoneyDetails(BigDecimal amount) {
        UserMoneyDetails userMoneyDetails = new UserMoneyDetails();
        userMoneyDetails.setUserId(UserContextHolder.getAppUserId());
        userMoneyDetails.setTitle("提现");
        userMoneyDetails.setContent(String.format("提现【%s】元", amount));
        userMoneyDetails.setMoney(amount);
        userMoneyDetails.setClassify(UserMoneyDetailsClassify.WITHDRAWAL.getCode());
        userMoneyDetails.setType(2);
        userMoneyDetails.setState(2);
        userMoneyDetailsDao.insert(userMoneyDetails);
    }

    @Transactional(rollbackFor = Exception.class)
    public void decrUserMoney(Long userId, BigDecimal amount) {
        userMoneyDao.decr(userId, amount);
    }
}
