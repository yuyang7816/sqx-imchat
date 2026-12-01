package com.sqx.app.helpCenter.helpClassify.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.helpCenter.helpClassify.domain.vo.HelpClassifyVo;
import com.sqx.app.helpCenter.helpClassify.db.service.IHelpClassifyService;
import com.sqx.app.helpCenter.helpClassify.domain.bo.HelpClassifyInfoBo;
import com.sqx.app.helpCenter.helpClassify.domain.bo.HelpClassifyPageBo;
import com.sqx.app.helpCenter.helpClassify.domain.bo.HelpClassifySaveBo;
import com.sqx.app.helpCenter.helpClassify.domain.bo.HelpClassifyUpdateBo;
import com.sqx.app.helpCenter.helpClassify.domain.entity.HelpClassify;
import com.sqx.app.helpCenter.helpClassify.service.HelpClassifyService;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.mybatis.utils.PageUtil;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * 服务实现类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-04 10:22:53
 */
@Service
public class HelpClassifyServiceImpl implements HelpClassifyService {

    @Resource
    private IHelpClassifyService iHelpClassifyService;

    @Override
    public void saveInfo(HelpClassifySaveBo helpClassifySaveBo) {
        HelpClassify helpClassify = new HelpClassify();
        BeanUtils.copyProperties(helpClassifySaveBo, helpClassify);

        iHelpClassifyService.save(helpClassify);
    }

    @Override
    public IPage<HelpClassifyVo> pageInfo(HelpClassifyPageBo helpClassifyPageBo) {
        Page<HelpClassify> initPage = PageUtil.initPage(helpClassifyPageBo.getPage(), helpClassifyPageBo.getLimit());

        QueryWrapper<HelpClassify> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .like(StringUtils.isNotBlank(helpClassifyPageBo.getHelpClassifyName()), HelpClassify::getHelpClassifyName, helpClassifyPageBo.getHelpClassifyName())
                .eq(Objects.nonNull(helpClassifyPageBo.getParentId()), HelpClassify::getParentId, helpClassifyPageBo.getParentId())
                .orderByDesc(HelpClassify::getCreateTime);

        IPage<HelpClassify> iPage = iHelpClassifyService.page(initPage, queryWrapper);
        List<HelpClassifyVo> voList = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(iPage.getRecords())) {
            for (HelpClassify record : iPage.getRecords()) {
                HelpClassifyVo vo = new HelpClassifyVo();
                BeanUtils.copyProperties(record, vo);

                voList.add(vo);
            }
        }

        IPage<HelpClassifyVo> voIPage = PageUtil.copyPage(iPage, voList);
        return voIPage;
    }

    @Override
    public HelpClassifyVo info(HelpClassifyInfoBo helpClassifyInfoBo) {
        HelpClassify helpClassify = iHelpClassifyService.getById(helpClassifyInfoBo.getHelpClassifyId());
        if (Objects.isNull(helpClassify)) {
            throw new BizException("信息不存在");
        }

        HelpClassifyVo vo = new HelpClassifyVo();
        BeanUtils.copyProperties(helpClassify, vo);
        return vo;
    }

    @Override
    public void updateInfo(HelpClassifyUpdateBo helpClassifyUpdateBo) {
        HelpClassify helpClassify = new HelpClassify();
        BeanUtils.copyProperties(helpClassifyUpdateBo, helpClassify);

        iHelpClassifyService.updateById(helpClassify);
    }

    @Override
    public void delete(HelpClassifyInfoBo helpClassifyInfoBo) {
        iHelpClassifyService.removeById(helpClassifyInfoBo.getHelpClassifyId());
    }
}
