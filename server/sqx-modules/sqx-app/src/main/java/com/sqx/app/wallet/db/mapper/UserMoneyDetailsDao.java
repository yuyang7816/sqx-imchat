package com.sqx.app.wallet.db.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.wallet.db.domain.bo.UserMoneyDetailsBO;
import com.sqx.app.wallet.db.domain.vo.UserMoneyDetailsVO;
import com.sqx.app.wallet.db.entity.UserMoneyDetails;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface UserMoneyDetailsDao extends BaseMapper<UserMoneyDetails> {

    IPage<UserMoneyDetailsVO> userMoneyDetails(Page<UserMoneyDetails> initPage, @Param("param") UserMoneyDetailsBO userMoneyDetailsBO);
}
