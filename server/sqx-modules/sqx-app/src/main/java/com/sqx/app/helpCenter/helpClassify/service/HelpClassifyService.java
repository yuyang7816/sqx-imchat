package com.sqx.app.helpCenter.helpClassify.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.helpCenter.helpClassify.domain.bo.HelpClassifyInfoBo;
import com.sqx.app.helpCenter.helpClassify.domain.bo.HelpClassifyPageBo;
import com.sqx.app.helpCenter.helpClassify.domain.bo.HelpClassifySaveBo;
import com.sqx.app.helpCenter.helpClassify.domain.bo.HelpClassifyUpdateBo;
import com.sqx.app.helpCenter.helpClassify.domain.vo.HelpClassifyVo;

/**
 *  服务类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-04 10:22:53
 */
public interface HelpClassifyService {

    void saveInfo(HelpClassifySaveBo helpClassifySaveBo);

    IPage<HelpClassifyVo> pageInfo(HelpClassifyPageBo helpClassifyPageBo);

    HelpClassifyVo info(HelpClassifyInfoBo helpClassifyInfoBo);

    void updateInfo(HelpClassifyUpdateBo helpClassifyUpdateBo);

    void delete(HelpClassifyInfoBo helpClassifyInfoBo);
}
