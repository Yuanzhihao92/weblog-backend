package com.zhyuan.weblog.module.common.config;

import org.mybatis.spring.annotation.MapperScan;
import org.mybatis.spring.annotation.MapperScans;
import org.springframework.context.annotation.Configuration;

/**
 * @author: yzh
 * @url: www.zhyuan.com
 * @date: 2026/9/3 10:24
 * @description:
 **/

@Configuration
@MapperScan("com.zhyuan.weblog.module.common.domain.mapper")
public class MybatisPlusConfig {

}
