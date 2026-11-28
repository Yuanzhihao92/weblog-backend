package com.zhyuan.weblog.jwt.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author: yzh
 * @url: www.zhyuan.com
 * @date: 2026/9/3 17:27
 * @description:
 **/
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LoginRspVO {
    private String token;
}
