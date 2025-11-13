package com.usermangment.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class JwtTokenHelper {

    private static final Long JWT_TOKEN_VALIDITY_MILLIS = 5l * 60000; // 5 mins
    private static final String SECRETE="fasfafacasdasfasxASFACASDFACASDFASFASFDAFASFASDAADSCSDFADCVSGCFVADX";

    //generate token with user name
    public  String generateToken(String userName){
        return Jwts.builder()
                .setSubject(userName)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis()+JWT_TOKEN_VALIDITY_MILLIS))
                .signWith(SignatureAlgorithm.HS512, SECRETE)
                .compact();
    }
    //retrieve userName from token
    private String  getUserName(String token){
        return Jwts.parser()
                .setSigningKey(SECRETE).parseClaimsJws(token).getBody().getSubject();
    }

    //check token has expired
    private boolean isTokenExpired(String token){
        Date expiration = Jwts.parser().setSigningKey(SECRETE)
                .parseClaimsJws(token)
                .getBody()
                .getExpiration();
        return expiration.before(new Date());
    }
    //validate token userName and its time interval
    public boolean validateToken(String userName , String token){
        String name = this.getUserName(token);
        return name.equals(userName)&& !this.isTokenExpired(token);
    }

}
