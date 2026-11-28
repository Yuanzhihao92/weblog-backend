package com.zhyuan.weblog.admin.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import springfox.documentation.builders.ApiInfoBuilder;
import springfox.documentation.builders.PathSelectors;
import springfox.documentation.builders.RequestHandlerSelectors;
import springfox.documentation.service.ApiInfo;
import springfox.documentation.service.Contact;
import springfox.documentation.spi.DocumentationType;
import springfox.documentation.spring.web.plugins.Docket;
import springfox.documentation.swagger2.annotations.EnableSwagger2WebMvc;

/**
 * @author: yzh
 * @url: www.zhyuan.com
 * @date: 2026/9/2 9:54
 * @description:
 **/

@Configuration
@EnableSwagger2WebMvc
@Profile("dev")
public class Knife4jAdminConfig {
    @Bean("adminApi")
    public Docket createApiDoc(){
        Docket docket = new Docket(DocumentationType.SWAGGER_2)
                .apiInfo(buildApiInfo())
                .groupName("admin 后台接口")
                .select()
//                指定controller扫描路径
                .apis(RequestHandlerSelectors.basePackage("com.zhyuan.weblog.admin.controller"))
                .paths(PathSelectors.any())
                .build();
        return docket;
    }

    private ApiInfo buildApiInfo(){
        return new ApiInfoBuilder()
                .title("admin接口文档")
                .description("weblog基于spring Boot + Vue 3.2 +Vite 4.3 开发的前后端分离博客")
                .termsOfServiceUrl("https://www.zhyuan.com/")
                .contact(new Contact("zhyuan","https://www.zhyuan.com","123456@qq.com"))
                .version("1.0")
                .build();
    }
}
