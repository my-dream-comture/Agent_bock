package com.itheima.myagent.utils;

import com.itheima.myagent.common.SecurityProperties;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;

import java.time.Instant;

import java.util.Date;
import java.util.UUID;

@Component
public class JwtUtil {

    private final SecurityProperties securityProperties;
    private static SecretKey KEY;
    private static Long expiration;

    public JwtUtil(SecurityProperties securityProperties) {
        this.securityProperties = securityProperties;
    }
    @PostConstruct
    public void init(){
        KEY = Keys.hmacShaKeyFor(securityProperties.getSecret().getBytes());
        expiration = securityProperties.getExpiration();

    }


    public static String getUUID()
    {
        return UUID.randomUUID().toString().replace("-", "");
    }
    /**
     * 创建token
     * @param username 用户名
     * @return token
     */
    public static String createToken(String username) {
        return Jwts.builder()
                .subject(username)
                .issuedAt(new Date())
                .expiration(Date.from(Instant.now().plusSeconds(expiration)))
                .signWith(KEY)
                .compact();
    }




    /**
     * 解析token
     * @param token token
     * @return Jws<Claims>
     */
    public static Jws<Claims> parseClaim(String token) {
        return Jwts.parser()
                .verifyWith(KEY)
                .build()
                .parseSignedClaims(token);
    }

    public static JwsHeader parseHeader(String token) {
        return parseClaim(token).getHeader();
    }

    public static Claims parsePayload(String token) {
        return parseClaim(token).getPayload();
    }


}
