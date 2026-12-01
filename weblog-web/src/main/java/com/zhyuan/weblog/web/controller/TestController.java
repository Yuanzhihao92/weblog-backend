package com.zhyuan.weblog.web.controller;

import com.zhyuan.weblog.module.common.aspect.ApiOperationLog;
import com.zhyuan.weblog.module.common.enums.ResponseCodeEnum;
import com.zhyuan.weblog.module.common.exception.BizException;
import com.zhyuan.weblog.module.common.utils.JsonUtil;
import com.zhyuan.weblog.module.common.utils.Response;
import com.zhyuan.weblog.web.model.User;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.stream.Collectors;

@RestController
@Slf4j
@Api(tags="首页模块")
public class TestController {

    @PostMapping("/admin/test")
    @ApiOperationLog(description = "测试接口")
    @ApiOperation(value = "测试接口")
    public Response test(@RequestBody @Validated User user) {
        //测试全局异常管理的运行异常捕获
//        int i = 1/0;
//        return Response.success();
//        throw new BizException(ResponseCodeEnum.PRODUCT_NOT_FOUND);

        log.info(JsonUtil.toJsonString(user));
        user.setCreateTime(LocalDateTime.now());
        user.setUpdateTime(LocalDate.now());
        user.setTime(LocalTime.now());

        return Response.success(user);

    }

//    public Response test(@RequestBody @Validated User user, BindingResult bindingResult) {
//        if(bindingResult.hasErrors()){
//            String errorMsg = bindingResult.getFieldErrors()
//                    .stream()
//                    .map(FieldError::getDefaultMessage)
//                    .collect(Collectors.joining(","));
//            return Response.fail(errorMsg);
//        }
//        // 返参
//        return Response.success();
//    }

//    测试时间序列化


    @PostMapping("/admin/update")
    @ApiOperationLog(description = "测试更新接口")
    @ApiOperation(value = "测试更新接口")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public Response testUpdate(){
        log.info("更新成功");
        return Response.success();
    }


}