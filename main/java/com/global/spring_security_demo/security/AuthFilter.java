package com.global.spring_security_demo.security;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.web.filter.OncePerRequestFilter;

import com.global.spring_security_demo.service.UserService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class AuthFilter extends OncePerRequestFilter{
    @Autowired
    private UserService userService;

    @Autowired
    private JwtTokenUtils jwtTokenUtils;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        String header=request.getHeader("Authorization");
        if(header==null || !header.startsWith("Bearer ")){
            filterChain.doFilter(request, response);
            return;
        }
        String token=header.substring(7);
        String username=JwtTokenUtils.getUsernameFromToken(token);
        if(username!=null && userService.findByusername(username).isPresent()){
            //validate token
            if(JwtTokenUtils.validateToken(token, username)){
                //get user details
                AppUserDetail userDetails = (AppUserDetail)userService.loadUserByUsername(username);
                //create authentication
                UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(userDetails,
                        null, userDetails.getAuthorities());
                authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                //set authentication in the context
                SecurityContextHolder.getContext().setAuthentication(authentication);
                
            }
        }
        filterChain.doFilter(request, response);//executte filter before each request you send
    }
    protected boolean isSwaggerUrl(String url) {
        return url.contains("swagger") || url.contains("v3/api-docs") || url.contains("webjars") || url.contains("favicon.ico");
    }




}
