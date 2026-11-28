package com.zhyuan.weblog.module.common.aspect;


import java.lang.annotation.*;

@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.METHOD})
@Documented
public @interface ApiOperationLog {
    /**
     *
     * API 切面日志记录
     *
     * @return
     */
    String description() default "";

}
