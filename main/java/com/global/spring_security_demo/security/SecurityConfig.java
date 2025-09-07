package com.global.spring_security_demo.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfiguration;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@EnableWebSecurity
@Configuration
public class SecurityConfig extends WebSecurityConfiguration {

    
    // protected void configure(HttpSecurity http)throws Exception{
    //     http.httpBasic(null).and().authorizeHttpRequests().antMatchers("/user/**").hasRole("USER").
    //     antMatchers("/role/**").hasRole("ADMIN").and().csrf().disable();

    // }


    @Autowired
    private UserDetailsService userDetailsService;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private JwtUnAuthResponse jwtUnAuthResponse;
    protected void configure(AuthenticationManagerBuilder auth)throws Exception{

        auth.userDetailsService(userDetailsService).passwordEncoder(passwordEncoder);
    }


    // protected void configure(HttpSecurity http) throws Exception {
        

    //     http.cors().and().csrf().disable()
    //         .exceptionHandling()
    //         .and().httpBasic()
    //         .uthenticationEntryPoint(jwtUnAuthResponse)
    //         .and()
    //         .sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS)
    //         .and()
    //         .authorizeRequests()
    //         .antlatchers("/api/v1/auth/login").permitAll()
    //         .anyRequest().authenticated()
    //         .and()
    //         .addFilterBefore(authFilter(), UsernamePasswordAuthenticationFilter.class);
    //         }
            
        // Define the authFilter() method
        private AuthFilter authFilter() {
            return new AuthFilter();
        }
        

 
}
