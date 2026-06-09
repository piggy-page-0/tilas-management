package com.example.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import java.util.Date;
import java.util.Map;
import java.util.HashMap;

/**
 * JWT令牌工具类
 * 提供生成和解析JWT令牌的功能
 */
public class JwtUtils {
    
    // 签名密钥（Base64编码）
    private static final String SECRET_KEY = "aXRoZWltYQ==";

    // 令牌过期时间（12小时）
    private static final long EXPIRATION_TIME = 12 * 60 * 60 * 1000;

    /**
     * 生成JWT令牌
     * @param claims 自定义声明信息
     * @return JWT令牌字符串
     */
    public static String generateToken(Map<String, Object> claims) {
        return Jwts.builder()
                .setClaims(claims)
                .signWith(SignatureAlgorithm.HS256, SECRET_KEY)
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .compact();
    }

    /**
     * 生成JWT令牌（简化版）
     * @param id 用户ID
     * @param username 用户名
     * @return JWT令牌字符串
     */
    public static String generateToken(Object id, String username) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("id", id);
        claims.put("username", username);
        return generateToken(claims);
    }

    /**
     * 解析JWT令牌
     * @param token JWT令牌字符串
     * @return 声明信息
     */
    public static Claims parseToken(String token) {
        return Jwts.parser()
                .setSigningKey(SECRET_KEY)
                .parseClaimsJws(token)
                .getBody();
    }

    /**
     * 验证JWT令牌是否有效
     * @param token JWT令牌字符串
     * @return 是否有效
     */
    public static boolean validateToken(String token) {
        try {
            parseToken(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * 从令牌中获取指定声明值
     * @param token JWT令牌字符串
     * @param key 声明键
     * @return 声明值
     */
    public static Object getClaim(String token, String key) {
        Claims claims = parseToken(token);
        return claims.get(key);
    }

    /**
     * 获取令牌过期时间
     * @param token JWT令牌字符串
     * @return 过期时间
     */
    public static Date getExpirationDate(String token) {
        Claims claims = parseToken(token);
        return claims.getExpiration();
    }

    /**
     * 检查令牌是否过期
     * @param token JWT令牌字符串
     * @return 是否过期
     */
    public static boolean isTokenExpired(String token) {
        Date expiration = getExpirationDate(token);
        return expiration.before(new Date());
    }
}