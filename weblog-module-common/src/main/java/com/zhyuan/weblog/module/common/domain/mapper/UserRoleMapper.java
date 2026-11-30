package com.zhyuan.weblog.module.common.domain.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zhyuan.weblog.module.common.domain.dos.UserRoleDO;

import java.util.List;

/**
 * @author: yzh
 * @url: www.zhyuan.com
 * @date: 2026/11/30 11:25
 * @description:
 **/
public interface UserRoleMapper extends BaseMapper<UserRoleDO> {
    default List<UserRoleDO> selectByUsername(String username){
        LambdaQueryWrapper<UserRoleDO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(UserRoleDO::getUsername,username);
        return selectList(wrapper);
    }
}
