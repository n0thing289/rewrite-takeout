package com.sky.utils;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;

import java.util.Date;
import java.util.Map;


public class JWTUtil {

    private static final String claimsName = "claims";

    public static String generate(Map<String, Object> claims, long expiresTime, String secretKey) {
        return JWT.create()
                .withClaim(claimsName, claims)
                .withExpiresAt(new Date(System.currentTimeMillis() + expiresTime))
                .sign(useHMAC256(secretKey));
    }

    /**
     * 给定token，密钥，进行校验
     * @param token 请求中的token
     * @param secretKey 配置的密钥
     * @throws JWTVerificationException
     */
    public static void verify(String token, String secretKey) throws JWTVerificationException {
        JWTVerifier verifier = JWT.require(useHMAC256(secretKey)).build();
        verifier.verify(token);
    }

    /**
     * 获得claims
     *
     * @param token
     * @return
     */
    public static Map<String, Object> getClaims(String token) {
        return JWT.decode(token).getClaim(claimsName).asMap();
    }

    /**
     * 使用这种方式获得加密后的key
     *
     * @param key
     * @return
     */
    public static Algorithm useHMAC256(String key) {
        return Algorithm.HMAC256(key);
    }
}
