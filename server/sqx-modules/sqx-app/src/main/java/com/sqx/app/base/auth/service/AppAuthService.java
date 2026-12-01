package com.sqx.app.base.auth.service;

import com.sqx.app.base.auth.domain.bo.PhoneCodeLoginBO;
import com.sqx.app.base.auth.domain.bo.PhonePasswordLoginBO;
import com.sqx.app.base.auth.domain.bo.PhoneRegisterBO;
import com.sqx.app.base.auth.domain.vo.LoginVO;
import com.sqx.common.core.domain.Result;

/**
 * @author chengming
 * @since 2025/4/22
 */
public interface AppAuthService {
    Result<LoginVO> phonePasswordLogin(PhonePasswordLoginBO phonePasswordLoginBO);

    Result<LoginVO> phoneCodeLogin(PhoneCodeLoginBO phoneCodeLoginBO);

    Result<LoginVO> phoneRegister(PhoneRegisterBO phoneRegisterBO);
}
