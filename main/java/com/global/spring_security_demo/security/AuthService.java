package com.global.spring_security_demo.security;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.UUID;

import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.global.spring_security_demo.entity.AppUser;
import com.global.spring_security_demo.entity.TokenInfo;
import com.global.spring_security_demo.service.TokenInfoService;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;

@Service
@Log4j2
@RequiredArgsConstructor
public class AuthService<AcesstokenDto> {

    private final AuthenticationManager authManager;

    private final HttpServletRequest httpRequest;
    private final TokenInfoService tokenInfoService;
    
    public JWTResponseDto login(String login, String password) {
        Authentication authentication = authManager.authenticate(
        new UsernamePasswordAuthenticationToken(login, password));
        log.debug("Valid userDetails credentials.");

        AppUserDetail userDetails= (AppUserDetail) authentication.getPrincipal();
        SecurityContextHolder.getContext().setAuthentication(authentication);
        log.debug("SecurityContextHolder updated. (login()]", login);

        TokenInfo tokenInfo=createLoginToken(login, userDetails.getId());
        return JWTResponseDto .builder()
        .accessToken(tokenInfo.getAccessToken())
        .refreshToken(tokenInfo.getRefreshToken())
        .build();
    }

    public TokenInfo createLoginToken(String userName, Long userId) {
            String userAgent=  httpRequest.getHeader(HttpHeaders.USER_AGENT);
            InetAddress ip= null;
            try {
              ip =InetAddress.getLocalHost();
            }catch (UnknownHostException e){
            // 1000 Auto-generated catch block
              e.printStackTrace();
            }
            String accessTokenId =UUID.randomUUID().toString();
            String accessToken= JwtTokenUtils.generateToken (userName, accessTokenId, false);
            log.info("Access token created. [tokenId()]", accessTokenId);


            String refreshTokenId =UUID.randomUUID().toString();
            String refreshToken= JwtTokenUtils.generateToken (userName, refreshTokenId, true);
            log.info("Refresh token created. [tokenId()]", accessTokenId);
            TokenInfo tokenInfo =new TokenInfo(accessToken, refreshToken);
            tokenInfo.setUser(new AppUser (userId));
            tokenInfo.setUserTextAgent(userAgent);
            tokenInfo.setLocalIpAddress(ip.getHostAddress());
            tokenInfo.setRemoteIpAdress(httpRequest.getRemoteAddr());
            //tokenInfo.setLoginInfo(createLoginInfofromlequestUserAgent());
            return tokenInfoService.save( tokenInfo);   

        }

    // public AcesstokenDto refershAccessToken(String refreshToken) {
    //     TokenInfo tokenInfo= tokenInfoService.findByrefreshToken(refreshToken);
    //     if (tokenInfo==null){
    //         log.error("Invalid refresh token. [refreshToken()]", refreshToken);
    //         throw new RuntimeException("Invalid refresh token.");
    //     }
    //     if (JwtTokenUtils.isTokenExpired(tokenInfo.getRefreshToken())){
    //         log.error("Expired refresh token. [refreshToken()]", refreshToken);
    //         throw new RuntimeException("Expired refresh token.");
    //     }
    //     String userName= JwtTokenUtils.getUsernameFromToken(tokenInfo.getRefreshToken());
    //     String newAccessTokenId =UUID.randomUUID().toString();
    //     String newAccessToken= JwtTokenUtils.generateToken (userName, newAccessTokenId, false);
    //     log.info("New access token created. [tokenId()]", newAccessTokenId);
    //     tokenInfo.setAccessToken(newAccessToken);
    //     tokenInfoService.save(tokenInfo);
    //     return new AcesstokenDto(newAccessToken);    

    //   }
    //   public void logout(String refreshToken) {
    //     TokenInfo tokenInfo= tokenInfoService.findByrefreshToken(refreshToken);
    //     if (tokenInfo!=null){
    //         tokenInfoService.save(tokenInfo);
    //         log.info("User logged out successfully. [userId()]", tokenInfo.getUser().getId());
    //     } else {
    //         log.warn("Attempt to logout with invalid refresh token. [refreshToken()]", refreshToken);
    //     }
    //   }
            
    }