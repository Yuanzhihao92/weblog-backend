package com.zhyuan.weblog.web;

import com.zhyuan.weblog.module.common.domain.dos.UserDO;
import com.zhyuan.weblog.module.common.domain.mapper.UserMapper;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Date;

@SpringBootTest
@Slf4j
class WeblogWebApplicationTests {

    @Test
    void contextLoads() {

    }

    @Test
    void testlog(){
        log.info("Info 日志");
        log.warn("warn 日志");
        log.error("error 日志");
        String author = "yzh";
        log.info("作者:{}",author);
    }

    @Autowired
    private UserMapper userMapper;

    @Test
    void insertTest() {
        // 构建数据库实体类
        UserDO userDO = UserDO.builder()
                .username("zhyuan4")
                .password("123456")
                .createTime(new Date())
                .updateTime(new Date())
                .isDeleted(false)
                .build();

        userMapper.insert(userDO);
    }


}
