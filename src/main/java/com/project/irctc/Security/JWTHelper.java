package com.project.irctc.Security;


import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

@Component
public class JWTHelper {

    private static final long JWT_EXPIRATION_TIME = 5*60*1000;
    private static final String secrect ="cvwhasdjfhdwicabsdjcduegfyebfduhfgyubjhebfaubvdcibekuavbiudabvkjbviubvijqdvvajcqdjwbviuadv";
    private Key key;


    //generating the key
    @PostConstruct
    public void init(){
        this.key = Keys.hmacShaKeyFor(secrect.getBytes());
    }

    //generating the token
    public String generateToken(UserDetails userDetails){

     return   Jwts.builder()
                .setSubject(userDetails.getUsername())
                .setExpiration(new Date(System.currentTimeMillis() + JWT_EXPIRATION_TIME))
                .setIssuedAt(new Date())
                .signWith(key, SignatureAlgorithm.HS512)
                .compact();

    }

    public Claims getClaims(String token){

        return Jwts
                .parser()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    //load user by token
    public String getUsernameByToken(String token){
        return getClaims(token).getSubject();

    }

    //validating the token
    public boolean isTokenValid(String token,UserDetails userDetails){
        String userName = getUsernameByToken(token);
        if (userName.equals(userDetails.getUsername()) && !isTokenExpired(token)) return true;
        return false;
    }

    //checking on Token Expiration
    private boolean isTokenExpired(String token) {
       return getClaims(token).getExpiration().before(new Date());
    }


}
