package com.sky.utils;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.sky.properties.JWTProperties;

import java.util.Date;
import java.util.Map;


public class JWTUtil {

    private static final String SECRET_KEY = JWTProperties.SECRET_KEY;
    private static final Date ExpiresTime = new Date(JWTProperties.EXPIRES_TIME *(1000*60) + System.currentTimeMillis());
    private static final  Algorithm HMAC256 = Algorithm.HMAC256(SECRET_KEY);

    public static String  generate(){
        return JWT.create()
                .withExpiresAt(ExpiresTime)
                .sign(HMAC256);
    }

    public static String generate(Map<String, Object> claims){
        return JWT.create()
                .withClaim("claims", claims)
                .withExpiresAt(ExpiresTime)
                .sign(HMAC256);
    }

    public static void verify(String token) throws JWTVerificationException {
        JWTVerifier verifier = JWT.require(HMAC256).build();
        verifier.verify(token);
    }


    public static Map<String, Object> getClaims(String token){
        return JWT.decode(token).getClaim("claims").asMap();
    }

    public static Map<String, Object> getClaimsByVerified(String token){
        verify(token);
        return getClaims(token);
    }
}
