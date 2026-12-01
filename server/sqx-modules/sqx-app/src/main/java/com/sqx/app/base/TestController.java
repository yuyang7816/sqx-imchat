package com.sqx.app.base;

import com.sqx.app.base.utils.map.AddressResult;
import com.sqx.app.base.utils.map.GoogleMapUtil;
import com.sqx.common.core.exception.SqxException;
import com.sqx.common.shiro.utils.JwtUtil;
import io.jsonwebtoken.Claims;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author chengming
 * @since 2025/5/13
 */
@RestController()
@RequestMapping("app/test")
public class TestController {
    @Autowired
    private JwtUtil jwtUtil;

    @GetMapping("test")
    public void test() {
        String token = "eyJhbGciOiJIUzUxMiJ9.eyJzdWJqZWN0IjoxNywiY3JlYXRlZCI6MTc0NzkwNzM2NzA1NSwiZXhwIjoxNzUwNDk5MzY3fQ.v4WgBGod3BHHkP2ZjWAtCv_H8clNMKtJStTqdDo6vblvUxGd4Jbpls9toK2WxEeclxmMbJdkYHKvfoOo6p8uTg";
        Claims claims = jwtUtil.getClaimByToken(token);

        if(claims == null || jwtUtil.isTokenExpired(claims.getExpiration())){
            throw new SqxException(jwtUtil.getHeader() + "失效，请重新登录", HttpStatus.UNAUTHORIZED.value());
        }

        //设置userId到request里，后续根据userId，获取用户信息
        Integer userId = (Integer) claims.get("subject");
        Long value = Long.valueOf(userId);
        System.out.println("userId = " + value);
    }
}
