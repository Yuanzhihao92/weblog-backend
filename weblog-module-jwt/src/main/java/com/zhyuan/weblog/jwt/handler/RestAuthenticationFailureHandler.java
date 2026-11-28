package com.zhyuan.weblog.jwt.handler;

import com.zhyuan.weblog.jwt.exception.UsernameOrPasswordNullException;
import com.zhyuan.weblog.jwt.utils.ResultUtil;
import com.zhyuan.weblog.module.common.enums.ResponseCodeEnum;
import com.zhyuan.weblog.module.common.utils.Response;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.stereotype.Component;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * @author: yzh
 * @url: www.zhyuan.com
 * @date: 2026/9/4 8:56
 * @description:
 **/
@Component
@Slf4j
public class RestAuthenticationFailureHandler implements AuthenticationFailureHandler {

    @Override
    public void onAuthenticationFailure(HttpServletRequest request, HttpServletResponse response, AuthenticationException exception) throws IOException, ServletException {
        log.warn("AuthenticationException: ",exception);
        if(exception instanceof UsernameOrPasswordNullException){
            //用户名或密码为空
            ResultUtil.fail(response, Response.fail(exception.getMessage()));
            return;
        }else if(exception instanceof BadCredentialsException){
            //用户名或密码错误
            ResultUtil.fail(response,Response.fail(ResponseCodeEnum.USERNAME_OR_PWD_ERROR));
            return;
        }

        ResultUtil.fail(response,Response.fail(ResponseCodeEnum.LOGIN_FAIL));



    }
}
