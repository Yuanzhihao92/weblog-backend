package com.zhyuan.weblog.jwt.exception;


import org.springframework.security.core.AuthenticationException;

/**
 * @author: yzh
 * @url: www.zhyuan.com
 * @date: 2026/9/3 17:04
 * @description:
 **/
public class UsernameOrPasswordNullException extends AuthenticationException {
    public UsernameOrPasswordNullException(String msg,Throwable cause){
        super(msg,cause);
    }
    public UsernameOrPasswordNullException(String msg){
        super(msg);
    }
}
