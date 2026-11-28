package com.zhyuan.weblog.module.common.domain.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zhyuan.weblog.module.common.domain.dos.UserDO;
import org.apache.ibatis.annotations.Mapper;

import javax.xml.ws.WebEndpoint;

/**
 * @author: yzh
 * @url: www.zhyuan.com
 * @date: 2026/9/3 10:32
 * @description:
 **/

public interface UserMapper extends BaseMapper<UserDO> {
    default UserDO findByUsername(String username){
        LambdaQueryWrapper<UserDO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(UserDO::getUsername,username);
        return selectOne(wrapper);
    }
}
