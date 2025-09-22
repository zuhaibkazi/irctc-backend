package com.project.irctc.Security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.MalformedJwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JWTAuthFilter extends OncePerRequestFilter {

    @Autowired
    private JWTHelper jwtHelper;
    @Autowired
    private CustomUserDetailsService userDetails;
    private static final Logger logger = LoggerFactory.getLogger(JWTAuthFilter.class);
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {


        //header se token nikaalo ...token is in the format
        //token="BEARER sdaifuisnuvb"
        String authHeader = request.getHeader("Authorization");
        String username= null;
        String token = null;

        if (authHeader!=null&&authHeader.startsWith("Bearer ")){

            try {
                logger.info("in filter try {}:" ,authHeader);
                //extracting the token from the header
                token=authHeader.substring(7);
                //getting username with the help of jwthelper
                username = jwtHelper.getUsernameByToken(token);

                if (username!=null&& SecurityContextHolder.getContext().getAuthentication()==null){
                    //adding authentication to security context
                    UserDetails userDetails = this.userDetails.loadUserByUsername(username);
                 if   (jwtHelper.isTokenValid(token,userDetails)){
                     UsernamePasswordAuthenticationToken authentication=
                             new UsernamePasswordAuthenticationToken(userDetails,null,userDetails.getAuthorities());
                     authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                     SecurityContextHolder.getContext().setAuthentication(authentication);
                     logger.info("security context me authentication set kiya gaya",authentication);
                 }

                }
                else {
                    logger.warn("username is null");
                }


            }
            catch (IllegalArgumentException e){
                logger.warn("unable to get JWT token {}",e.getClass().getName());
            e.printStackTrace();
            }
            catch (ExpiredJwtException e){
                logger.warn("JWT token expired {}",e.getClass().getName());
                e.printStackTrace();
            }
            catch (MalformedJwtException e){
                logger.warn("unable to get JWT token {}",e.getClass().getName());
                e.printStackTrace();
            }
            catch (Exception e){
                logger.warn("unable to get token",e.getClass().getName());
                e.printStackTrace();
            }
        }



        filterChain.doFilter(request,response);
    }
}
