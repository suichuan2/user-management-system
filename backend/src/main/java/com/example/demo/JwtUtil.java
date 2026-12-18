package com.example.demo;

import  io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.security.Keys;

import java.security.Key;
import java.util.Date;


public class JwtUtil {
    //外挂密钥
    private static  final String SECRET = "12345678901234567890123456789012";
//过期时间
    private static  final long EXPIRATION_TIME = 3600_000;//1小时

    //生成token
    public static String generateToken(String username) {
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + EXPIRATION_TIME);
        Key key = Keys.hmacShaKeyFor(SECRET.getBytes());
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(now)// 签发时间
                .setExpiration(expiryDate)// 过期时间
                .signWith(key, SignatureAlgorithm.HS256)// 签名算法
                .compact();
    }
    //解析token
    public static Claims parseToken(String token) {
        Key key = Keys.hmacShaKeyFor(SECRET.getBytes());
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
}
