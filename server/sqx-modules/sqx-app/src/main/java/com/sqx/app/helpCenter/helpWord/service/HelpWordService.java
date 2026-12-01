package com.sqx.app.helpCenter.helpWord.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.helpCenter.helpWord.domain.bo.HelpWordInfoBo;
import com.sqx.app.helpCenter.helpWord.domain.bo.HelpWordPageBo;
import com.sqx.app.helpCenter.helpWord.domain.bo.HelpWordSaveBo;
import com.sqx.app.helpCenter.helpWord.domain.bo.HelpWordUpdateBo;
import com.sqx.app.helpCenter.helpWord.domain.vo.HelpWordVo;

/**
 *  服务类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-04 10:24:01
 */
public interface HelpWordService {

    void saveInfo(HelpWordSaveBo helpWordSaveBo);

    IPage<HelpWordVo> pageInfo(HelpWordPageBo helpWordPageBo);

    HelpWordVo info(HelpWordInfoBo helpWordInfoBo);

    void updateInfo(HelpWordUpdateBo helpWordUpdateBo);

    void delete(HelpWordInfoBo helpWordInfoBo);
}
