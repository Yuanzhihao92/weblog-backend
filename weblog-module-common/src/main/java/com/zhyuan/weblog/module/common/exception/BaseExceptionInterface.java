package com.zhyuan.weblog.module.common.exception;

/**
 * @author: yzh
 * @url: www.zhyuan.com
 * @date: 2026/9/1 22:10
 * @description: 全局异常接口
 **/
public interface BaseExceptionInterface {
    String getErrorCode();

    String getErrorMessage();
}
