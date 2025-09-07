package com.global.spring_security_demo.service;


import org.springframework.stereotype.Service;

import com.global.spring_security_demo.entity.TokenInfo;
import com.global.spring_security_demo.repository.TokenInfoRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TokenInfoService {

     private final TokenInfoRepo tokenInfoRepo;


    public TokenInfo  findById(Long id){
        return tokenInfoRepo.findById(id).orElse(null);
    }

    public TokenInfo  findByrefreshToken(String name){
        return tokenInfoRepo.findByrefreshToken(name);
    }

    public TokenInfo save(TokenInfo entity){
        return tokenInfoRepo.save(entity);
    }

}
