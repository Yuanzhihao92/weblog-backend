package com.zhyuan.weblog.jwt.utils;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.security.SignatureException;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.CredentialsExpiredException;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.sql.Date;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Base64;

/**
 * @author: yzh
 * @url: www.zhyuan.com
 * @date: 2026/9/3 15:36
 * @description:
 **/
@Component
public class JwtTokenHelper  implements InitializingBean {

    @Value("${jwt.issuer}")
    private String issuer;

    /**
     * 密钥
     */
    private Key key;

    /**
     * JwT 解析
     */
    private JwtParser jwtParser;

    /**
     * 解码配置文件中配置的Base 64编码 key 为密钥
     * @param base64Key
     */
    @Value("${jwt.secret}")
    public void setBase64Key(String base64Key){
        key = Keys.hmacShaKeyFor(Base64.getDecoder().decode(base64Key));
    }

    /**
     * 初始化 JwtParser
     * @throws Exception
     */
    @Override
    public void afterPropertiesSet() throws Exception {
        jwtParser = Jwts.parserBuilder().requireIssuer(issuer)
                .setSigningKey(key).setAllowedClockSkewSeconds(10)
                .build();
    }

    @Value("${jwt.tokenExpireTime}")
    private Long tokenExpireTime;

    /**
     * 生成token
     * @param username
     * @return
     */
    public String generateToken(String username){
        LocalDateTime now = LocalDateTime.now();
        //token 过期时间
        LocalDateTime expireTime = now.plusHours(1);

        return Jwts.builder().setSubject(username)
                .setIssuer(issuer)
                .setIssuedAt(Date.from(now.atZone(ZoneId.systemDefault()).toInstant()))
                .setExpiration(Date.from(expireTime.atZone(ZoneId.systemDefault()).toInstant()))
                .signWith(key)
                .compact();
    }

    /**
     * 解析 token
     * @param token
     * @return
     */
    public Jws<Claims> parseToken(String token){
        try{
            return jwtParser.parseClaimsJws(token);
        }catch (SignatureException | MalformedJwtException | UnsupportedJwtException | IllegalArgumentException e){
            throw new BadCredentialsException("Token 不可用",e);
        }catch (ExpiredJwtException e){
            throw new CredentialsExpiredException("token 失效",e);
        }
    }

    /**
     * 生成一个Base64的安全密钥
     * @return
     */
    private static String generateBase64Key(){
        //生成安全密钥
        Key secretKey = Keys.secretKeyFor(SignatureAlgorithm.HS512);

        // 密钥进行base64编码
        String base64key = Base64.getEncoder().encodeToString(secretKey.getEncoded());

        return base64key;

    }

    /**
     * 校验 Token 是否可用
     * @param token
     * @return
     */
    public void validateToken(String token) {
        jwtParser.parseClaimsJws(token);
    }

    /**
     * 解析 Token 获取用户名
     * @param token
     * @return
     */
    public String getUsernameByToken(String token) {
        try {
            Claims claims = jwtParser.parseClaimsJws(token).getBody();
            String username = claims.getSubject();
            return username;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }



    public static void main(String[] args){
        String key = generateBase64Key();
        System.out.println("key："+key);
    }



}
