package com.global.spring_security_demo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
@Setter
@Getter
@Entity
@Table(name="sec_token_info")
public class TokenInfo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(length=800 )
    private String accessToken;
    @NotBlank
    @Column(length=800 )
    private String refreshToken;
    
    private String userTextAgent;
    private String LocalIpAddress;
    private String remoteIpAdress;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinColumn(name="USER_ID",referencedColumnName = "ID")
    private AppUser user;

    public TokenInfo(String accessToken, String refreshToken) {
        super();
        this.accessToken = accessToken;
        this.refreshToken = refreshToken;

    }

}
