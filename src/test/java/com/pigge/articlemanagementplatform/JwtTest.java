package com.pigge.articlemanagementplatform;


import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.Claim;
import com.auth0.jwt.interfaces.DecodedJWT;
import org.junit.jupiter.api.Test;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class JwtTest {

    @Test
    public void testGenJwt() {
//        生成jwt令牌的测试代码
        Map<String, Object> claims = new HashMap<>();
        claims.put("id", 1);
        claims.put("username", "admin");
//         生成jwt令牌
        String token = JWT.create()
                .withClaim("user", claims) // 添加载荷
                .withExpiresAt(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 12)) // 添加过期时间
                .sign(Algorithm.HMAC256("pigge")); // 指定算法 添加密钥
        System.out.println(token);
    }

    @Test
    public void testParseJwt() {
        String token = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9." +
                "eyJ1c2VyIjp7ImlkIjoxLCJ1c2VybmFtZSI6ImFkbWluIn0sImV4cCI6MTc2MzA4NDk4MH0." +
                "gEShS1TORg2FrN7Qf1Yc61vVifHMinAmW_v4wfrQsUc";
//         提供密钥
        JWTVerifier jwtVerifier = JWT.require(Algorithm.HMAC256("pigge")).build();
//         解析jwt令牌
        DecodedJWT decodedJWT = jwtVerifier.verify(token);
//         获取载荷
        Map<String, Claim> claims = decodedJWT.getClaims();
//         获取载荷中的信息
        System.out.println(claims.get("user"));
    }
}
