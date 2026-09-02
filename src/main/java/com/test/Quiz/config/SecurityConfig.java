package com.test.Quiz.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    // Configure HTTP security
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
       return http
               .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/user/saveUser")
                        .permitAll()
                        .anyRequest()
                        .authenticated() // all endpoints require authentication
                )
                .httpBasic(Customizer.withDefaults())// also allow basic auth
                .build();
    }
    @Bean
    public AuthenticationProvider authenticateProvider(UserDetailsService userDetailsService) {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider(userDetailsService);
        provider.setPasswordEncoder(org.springframework.security.crypto.password.NoOpPasswordEncoder.getInstance()); //For no need to get ByCrypted the password
//        provider.setPasswordEncoder(new BCryptPasswordEncoder(12));
//        provider.setUserDetailsService(userDetailsService);

        return provider;

//    	Here we have to create our own userDetailsService 
    }
//    // Define the user with username and password
//    @Bean
//    public UserDetailsService userDetailsService() {
//        UserDetails user = User
//                .withUsername("idrus")
//                .password("{noop}idrus@129") // {noop} means no password encoding
//                .roles("USER")
//                .build();
//        UserDetails user1 = User
//                .withUsername("basha")
//                .password("{noop}idrus@129") // {noop} means no password encoding
//                .roles("Dev")
//                .build();
//        return new InMemoryUserDetailsManager(user, user1);
//    }


}
