package com.zhyuan.weblog.jwt.utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.zhyuan.weblog.module.common.utils.Response;
import java.io.IOException;
import org.springframework.http.HttpStatus;

import javax.servlet.http.HttpServletResponse;
import java.io.PrintWriter;


/**
 * @author: yzh
 * @url: www.zhyuan.com
 * @date: 2026/9/4 8:43
 * @description:
 **/
public class ResultUtil {
    /**
     * 成功响应参数
     * @param response
     * @param result
     * @throws IOException
     */
    public static void ok(HttpServletResponse response, Response<?> result) throws IOException{
        response.setCharacterEncoding("UTF-8");
        response.setStatus(HttpStatus.OK.value());
        response.setContentType("application/json");
        PrintWriter writer = response.getWriter();

        ObjectMapper mapper = new ObjectMapper();
        writer.write(mapper.writeValueAsString(result));
        writer.flush();
        writer.close();
    }

    /**
     * 失败响应参数
     * @param response
     * @param result
     * @throws IOException
     */
    public static void fail(HttpServletResponse response,Response<?> result) throws IOException{
        response.setCharacterEncoding("UTF-8");
        response.setStatus(HttpStatus.OK.value());
        response.setContentType("application/json");
        PrintWriter writer = response.getWriter();

        ObjectMapper mapper = new ObjectMapper();
        writer.write(mapper.writeValueAsString(result));
        writer.flush();
        writer.close();

    }

    /**
     * 失败响应参数
     * @param response
     * @param result
     * @throws IOException
     */
    public static void fail(HttpServletResponse response,int status, Response<?> result) throws IOException{
        response.setCharacterEncoding("UTF-8");
        response.setStatus(status);
        response.setContentType("application/json");
        PrintWriter writer = response.getWriter();

        ObjectMapper mapper = new ObjectMapper();
        writer.write(mapper.writeValueAsString(result));
        writer.flush();
        writer.close();

    }
}
