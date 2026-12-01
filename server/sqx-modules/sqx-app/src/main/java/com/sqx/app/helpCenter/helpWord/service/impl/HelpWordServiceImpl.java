package com.sqx.app.helpCenter.helpWord.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.helpCenter.helpWord.domain.vo.HelpWordVo;
import com.sqx.app.helpCenter.helpWord.db.service.IHelpWordService;
import com.sqx.app.helpCenter.helpWord.domain.bo.HelpWordInfoBo;
import com.sqx.app.helpCenter.helpWord.domain.bo.HelpWordPageBo;
import com.sqx.app.helpCenter.helpWord.domain.bo.HelpWordSaveBo;
import com.sqx.app.helpCenter.helpWord.domain.bo.HelpWordUpdateBo;
import com.sqx.app.helpCenter.helpWord.domain.entity.HelpWord;
import com.sqx.app.helpCenter.helpWord.service.HelpWordService;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.mybatis.utils.PageUtil;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 *  服务实现类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-04 10:24:01
 */
@Service
public class HelpWordServiceImpl implements HelpWordService {

    @Resource
    private IHelpWordService iHelpWordService;

    @Override
    public void saveInfo(HelpWordSaveBo helpWordSaveBo) {
        HelpWord helpWord = new HelpWord();
        BeanUtils.copyProperties(helpWordSaveBo, helpWord);

        iHelpWordService.save(helpWord);
    }

    @Override
    public IPage<HelpWordVo> pageInfo(HelpWordPageBo helpWordPageBo) {
        Page<HelpWord> initPage = PageUtil.initPage(helpWordPageBo.getPage(), helpWordPageBo.getLimit());

        QueryWrapper<HelpWord> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(Objects.nonNull(helpWordPageBo.getHelpClassifyId()), HelpWord::getHelpClassifyId, helpWordPageBo.getHelpClassifyId())
                .orderByDesc(HelpWord::getCreateTime);

        IPage<HelpWord> iPage = iHelpWordService.page(initPage, queryWrapper);
        List<HelpWordVo> voList = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(iPage.getRecords())) {
            for (HelpWord record : iPage.getRecords()) {
                HelpWordVo vo = new HelpWordVo();
                BeanUtils.copyProperties(record, vo);

                voList.add(vo);
            }
        }

        IPage<HelpWordVo> voIPage = PageUtil.copyPage(iPage, voList);
        return voIPage;
    }

    @Override
    public HelpWordVo info(HelpWordInfoBo helpWordInfoBo) {
        HelpWord helpWord = iHelpWordService.getById(helpWordInfoBo.getHelpWordId());
        if (Objects.isNull(helpWord)) {
            throw new BizException("信息不存在");
        }

        HelpWordVo vo = new HelpWordVo();
        BeanUtils.copyProperties(helpWord, vo);
        return vo;
    }

    @Override
    public void updateInfo(HelpWordUpdateBo helpWordUpdateBo) {
        HelpWord helpWord = new HelpWord();
        BeanUtils.copyProperties(helpWordUpdateBo, helpWord);

        iHelpWordService.updateById(helpWord);
    }

    @Override
    public void delete(HelpWordInfoBo helpWordInfoBo) {
        iHelpWordService.removeById(helpWordInfoBo.getHelpWordId());
    }
}
