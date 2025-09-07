package com.global.spring_security_demo.security;

import java.util.Calendar;
import java.util.Date;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.util.Assert;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import lombok.extern.log4j.Log4j2;
@Component
@Log4j2
public class JwtTokenUtils {
    // import io.jsonwebtoken.Claims;
    private static String TOKEN_SECRET;
    private static Long ACCESS_TOKEN_VALIDITY;
    private static Long REFRESH_TOKEN_VALIDITY;
    // import io.jsonwebtoken.Jwts;

    public JwtTokenUtils(@Value("$(auth.secret)") String secret, @Value("$(auth.access.expiration)") Long accessValidity,
    @Value("$(auth.refresh.expiration)") Long refreshValidity) {
    Assert.notNull(accessValidity, "Validity must not be null");
    Assert.hasText(secret, "Validity must not be null or empty");

    TOKEN_SECRET =secret;

    ACCESS_TOKEN_VALIDITY =accessValidity;
    REFRESH_TOKEN_VALIDITY=refreshValidity;
    }
    public static String generateToken(final String username, final String tokenId, boolean isRefresh) {
        return Jwts.builder()
                .setId(tokenId)
                .setSubject(username)
                .setIssuedAt(new Date())
                .setIssuer("app-Service")
                .setExpiration(calcTokenExpirationDate(isRefresh))
                .claim("created", Calendar.getInstance().getTime())
                .signWith(SignatureAlgorithm.HS512, TOKEN_SECRET).compact();
 
        }
    private static Date calcTokenExpirationDate(boolean isRefresh) {
        Calendar calendar=Calendar.getInstance();
        if(isRefresh){
            calendar.add(Calendar.SECOND, REFRESH_TOKEN_VALIDITY.intValue());
        }else{
            calendar.add(Calendar.SECOND, ACCESS_TOKEN_VALIDITY.intValue());
        }
        return calendar.getTime();
    }
    public static String getUsernameFromToken(String token){

        Claims claims=getClaims(token);
        return claims.getSubject();
    }


    public static String getTokenIdFromToken(String token){
        Claims claims = getClaims(token);
        return claims.getId();
    }
 
    private static Claims getClaims(String token) {
        return Jwts.parser().setSigningKey(TOKEN_SECRET).build().parseClaimsJws(token).getBody();
    }


    public static boolean validateToken(String token, String username){
        String tokenUsername=getUsernameFromToken(token);
        return (tokenUsername.equals(username)&& !isTokenExpired(token));
    }
    static boolean isTokenExpired(String token){
        Date expiration = Jwts.parser().setSigningKey(TOKEN_SECRET).build().parseClaimsJws(token).getBody().getExpiration();
        return expiration.before(new Date());
    }

    


    
}

