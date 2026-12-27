package robot.systemback.utils;


import java.util.Date;
import java.util.Map;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtBuilder;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import java.nio.charset.StandardCharsets;

public class JWTUtils {
    /**
     * 生成JWT令牌（JSON Web Token）
     *
     * @param secretKey  签名密钥，用于对令牌进行签名，防止令牌被篡改或伪造
     * @param ttlMillis  令牌有效期时长（毫秒），例如 3600000 表示1小时
     * @param claims     私有声明，存放业务自定义数据（如用户ID、用户名、角色等）
     * @return 完整的JWT字符串，格式为 "头部.载荷.签名" 三段式
     */
    public static String createJWT(String secretKey, long ttlMillis, Map<String,Object> claims) {
        // ① 指定签名算法：HS256（HMAC-SHA256），属于对称加密算法，签名与验权使用同一个密钥
        SignatureAlgorithm signatureAlgorithm = SignatureAlgorithm.HS256;
        // ② 计算过期时间的时间戳：当前系统时间 + 有效时长
        long expMillis =System.currentTimeMillis() + ttlMillis;
        // ③ 将时间戳转换为Date对象，作为JWT的exp（expiration time）声明
        Date exp = new Date(expMillis);
        // ④ 构建JWT：通过建造者模式链式设置头部、载荷和签名信息
        JwtBuilder  jwtBuilder = Jwts.builder()
                // ④-1 设置私有声明（载荷数据），必须放在最前面，否则默认声明会被覆盖
                .setClaims(claims)
                // ④-2 使用签名算法和密钥对JWT进行签名，密钥按UTF-8编码转为字节数组
                .signWith(signatureAlgorithm,secretKey.getBytes(StandardCharsets.UTF_8))
                // ④-3 设置过期时间；由于每次调用当前时间都不同，生成的签名也随之不同
                .setExpiration(exp);

        // ⑤ 完成构建：将头部、载荷、签名三部分分别Base64编码后，用"."拼接成最终的JWT字符串
        return jwtBuilder.compact();

    }
    /**
     * 解析并校验JWT令牌
     * 使用签名密钥对令牌进行验签，验签通过后提取载荷中的私有声明数据；
     * 若令牌被篡改、签名不匹配或已过期，将抛出对应异常。
     *
     * @param secretKey 签名密钥，必须与生成令牌时使用的密钥一致
     * @param jwt       待解析的JWT字符串（形如 "头部.载荷.签名" 三段式）
     * @return 载荷中的声明数据（Claims对象），可从中取出用户ID、用户名等信息
     */
    public static Claims parseJWT(String secretKey, String jwt) {
        // ① 创建解析器构造器，并设置与生成时相同的签名密钥（UTF-8编码）用于验签
        // ② 调用parseClaimsJws解析令牌：内部自动完成签名校验与过期时间校验，任一不通过即抛出异常
        // ③ 通过getBody()取出载荷部分，即生成时存入的私有声明数据
        Claims claims =Jwts.parserBuilder()
                .setSigningKey(secretKey.getBytes(StandardCharsets.UTF_8))
                .build()
                .parseClaimsJws(jwt).getBody();
        // 返回解析得到的声明数据，供业务层获取用户信息
        return claims;
    }
}