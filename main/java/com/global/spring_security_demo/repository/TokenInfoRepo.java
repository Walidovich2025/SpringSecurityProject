package com.global.spring_security_demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.global.spring_security_demo.entity.TokenInfo;

@Repository
public interface TokenInfoRepo extends JpaRepository<TokenInfo, Long> {
    TokenInfo findByrefreshToken(String refreshToken);

}
