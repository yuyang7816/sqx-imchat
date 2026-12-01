package com.sqx.app.wallet.db.mapper;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.wallet.db.domain.bo.PayDetailsPageBo;
import com.sqx.app.wallet.db.entity.PayDetails;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sqx.app.wallet.db.domain.vo.PayDetailsVo;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 * 用户支付详情 Mapper 接口
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-20 15:56:10
 */
public interface PayDetailsMapper extends BaseMapper<PayDetails> {

    IPage<PayDetailsVo> pageInfo(Page<PayDetails> initPage, @Param("param") PayDetailsPageBo payDetailsPageBo);

    BigDecimal sumAmount(@Param("platform") int platform, @Param("tradeType") String tradeType, @Param("startTime") LocalDateTime startTime, @Param("endTime") LocalDateTime endTime);
}
