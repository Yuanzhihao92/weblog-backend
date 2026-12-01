package com.zhyuan.weblog.module.common.enums;

import com.zhyuan.weblog.module.common.exception.BaseExceptionInterface;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author: yzh
 * @url: www.zhyuan.com
 * @date: 2026/9/1 22:11
 * @description:
 **/

@Getter
@AllArgsConstructor
public enum ResponseCodeEnum implements BaseExceptionInterface {

    SYSTEM_ERROR("10000","存在问题，正在修复..."),
    PRODUCT_NOT_FOUND("20000","产品不存在（测试使用）"),
    PARAM_NOT_VALID("10001", "参数错误"),
    LOGIN_FAIL("20000","登录失败"),
    USERNAME_OR_PWD_ERROR("20001","用户名密码错误"),
    UNTHORIZED("20002","权限不足，请先登录"),
    FORBIDDEN("20004", "演示账号仅支持查询操作！"),

    ;


    private String errorCode;
    private String errorMessage;
}
