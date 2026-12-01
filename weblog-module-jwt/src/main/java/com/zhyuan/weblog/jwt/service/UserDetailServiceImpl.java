package com.zhyuan.weblog.jwt.service;

import com.zhyuan.weblog.jwt.exception.UsernameOrPasswordNullException;
import com.zhyuan.weblog.module.common.domain.dos.UserDO;
import com.zhyuan.weblog.module.common.domain.dos.UserRoleDO;
import com.zhyuan.weblog.module.common.domain.mapper.UserMapper;
import com.zhyuan.weblog.module.common.domain.mapper.UserRoleMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * @author: yzh
 * @url: www.zhyuan.com
 * @date: 2026/9/3 16:45
 * @description:
 **/
@Service
@Slf4j
public class UserDetailServiceImpl implements UserDetailsService {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private UserRoleMapper userRoleMapper;



    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        UserDO userDO = userMapper.findByUsername(username);

        if(Objects.isNull(userDO)){
            throw new UsernameOrPasswordNullException("该用户不存在");
        }

        List<UserRoleDO> roleDOs = userRoleMapper.selectByUsername(username);

        String[] roleArr = null;

        if(!CollectionUtils.isEmpty(roleDOs)){
            List<String> roles = roleDOs.stream().map(p->p.getRole()).collect(Collectors.toList());
            roleArr = roles.toArray(new String[roles.size()]);
        }

        //从数据库查询
        return User.withUsername(userDO.getUsername())
                .password(userDO.getPassword())
                .authorities(roleArr)
                .build();
    }
}
