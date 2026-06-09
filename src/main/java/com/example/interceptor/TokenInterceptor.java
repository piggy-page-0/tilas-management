package com.example.interceptor;

import com.example.utils.JwtUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

//@Component
public class TokenInterceptor implements HandlerInterceptor {
    private static final Logger log = LoggerFactory.getLogger(TokenInterceptor.class);

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler){


        String token = request.getHeader("token");
        if(token == null || token.isEmpty()){
            log.info("请求头中缺少token");
            response.setStatus(401);
            return false;
        }
        if(!JwtUtils.validateToken(token)){
            log.info("token无效");
            response.setStatus(401);
            return false;
        }
        log.info("token有效，放行");
        return true;

    }
}
