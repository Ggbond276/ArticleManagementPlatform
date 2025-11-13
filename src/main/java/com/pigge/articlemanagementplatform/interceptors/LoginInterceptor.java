package com.pigge.articlemanagementplatform.interceptors;

import com.pigge.articlemanagementplatform.constant.HttpStatus;
import com.pigge.articlemanagementplatform.utils.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.Map;

@Component
public class LoginInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {

        String token = request.getHeader("Authorization");
        try {
//            验证通过就放行
            Map<String, Object> claims = JwtUtil.parseToken(token);
            return true;
        } catch (Exception e) {
//            验证不通过就返回401
            response.setStatus(HttpStatus.UNAUTHORIZED);
            return false;
        }
    }
}
