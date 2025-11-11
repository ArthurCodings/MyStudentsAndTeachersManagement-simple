package com.example.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.SignatureException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Date;
import java.util.Map;

//jwt令牌工具类
public class JwtUtils {
    private static final Logger logger = LoggerFactory.getLogger(JwtUtils.class);
    private static final String JWT_SECRET = "1234567";//密钥
    private static final long EXPIRE_TIME = 12 * 60 * 60 * 1000;//令牌过期时间
    
    //生成令牌
    public static String generateToken(Map<String, Object> claims) {
        try {
            String token = Jwts.builder()//创建令牌
                    .setClaims(claims)//添加自定义属性
                    .setExpiration(new Date(System.currentTimeMillis() + EXPIRE_TIME))//设置过期时间
                    .signWith(SignatureAlgorithm.HS256, JWT_SECRET)//设置签名算法和密钥
                    .compact();//压缩生成令牌
            return token;
        } catch (Exception e) {
            logger.error("生成Token失败: ", e);
            return null;
        }
    }
    
    //解析令牌
    public static Claims parse(String token) {
        try {
            return Jwts.parser()//解析令牌
                    .setSigningKey(JWT_SECRET)//设置密钥
                    .parseClaimsJws(token)//解析令牌
                    .getBody();//获取自定义属性
        } catch (ExpiredJwtException e) {
            logger.error("Token已过期: ", e);
            return null;
        } catch (SignatureException e) {
            logger.error("Token签名不正确: ", e);
            return null;
        } catch (Exception e) {
            logger.error("解析Token失败: ", e);
            return null;
        }
    }
}
