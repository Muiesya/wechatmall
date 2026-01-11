package com.wechatmall.util;

import com.wechatmall.constant.SystemConstant;
import com.wechatmall.entity.CheckResult;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.util.Base64;
import java.util.Date;

public class JwtUtils {

    /**
     * 生成 JWT
     */
    public static String createJWT(String id, String subject, long ttlMillis) {
        long nowMillis = System.currentTimeMillis();
        Date now = new Date(nowMillis);

        SecretKey secretKey = generalKey();

        JwtBuilder builder = Jwts.builder()
                .setId(id)
                .setSubject(subject)
                .setIssuer("mueisya")
                .setIssuedAt(now)
                // ✅ 正确写法（key 在前，算法在后）
                .signWith(secretKey, SignatureAlgorithm.HS256);

        if (ttlMillis > 0) {
            builder.setExpiration(new Date(nowMillis + ttlMillis));
        }
        return builder.compact();
    }

    /**
     * 验证 JWT
     */
    public static CheckResult validateJWT(String jwtStr) {
        CheckResult checkResult = new CheckResult();
        try {
            Claims claims = parseJWT(jwtStr);
            checkResult.setSuccess(true);
            checkResult.setClaims(claims);
        } catch (ExpiredJwtException e) {
            checkResult.setErrCode(SystemConstant.JWT_ERRCODE_EXPIRE);
            checkResult.setSuccess(false);
        } catch (JwtException e) {
            checkResult.setErrCode(SystemConstant.JWT_ERRCODE_FAIL);
            checkResult.setSuccess(false);
        }
        return checkResult;
    }

    /**
     * 生成 HmacSHA256 Key（⚠️ 不再使用 AES）
     */
    public static SecretKey generalKey() {
        byte[] keyBytes = Base64.getDecoder()
                .decode(SystemConstant.JWT_SECERT);
        // ✅ 官方推荐
        return Keys.hmacShaKeyFor(keyBytes);
    }

    /**
     * 解析 JWT
     */
    public static Claims parseJWT(String jwt) {
        SecretKey secretKey = generalKey();
        return Jwts.parser()
                .verifyWith(secretKey)
                .build()
                .parseSignedClaims(jwt)
                .getPayload();
    }
}
