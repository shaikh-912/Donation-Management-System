package com.DMS.Project.Config;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.DMS.Project.Service.SecurityCustomUserDetailService;

@Configuration
public class SpringSecurityConfig {

    @Autowired
    private SecurityCustomUserDetailService customUserDetailService;
    @Autowired
    private CustomSuccessHandler customSuccessHandler;
    @Bean
    public DaoAuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(customUserDetailService);
        provider.setPasswordEncoder(passwordEncoder());
        return provider;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception{
        return configuration.getAuthenticationManager();
    }
    @Bean 
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {

        httpSecurity
            .authenticationProvider(authenticationProvider())
            .authorizeHttpRequests(auth -> {
                auth.requestMatchers("/admin/**").hasRole("ADMIN")
                .requestMatchers("/donor/**").hasRole("DONOR")
                .requestMatchers("/needy/**").hasRole("NEEDY")
                .requestMatchers("/user/**").hasRole("USER")
                .requestMatchers(
                "/",
                "/home",
                "/login",
                "/signup",
                    
                "/do-register",
                "/css/**",
                "/js/**",
                "/images/**",
                "/error"
            ).permitAll()
                .anyRequest().authenticated();
                // auth.requestMatchers("/postNeed").authenticated();

            });
            // .formLogin(org.springframework.security.config.Customizer.withDefaults());
            httpSecurity.formLogin(form->{
                form.loginPage("/login")
                 .loginProcessingUrl("/login")         // POST URL for login
                .usernameParameter("email")           // if using email as username
                .successHandler(customSuccessHandler)
                .passwordParameter("password")
                .defaultSuccessUrl("/dashboard", true);
            });


        return httpSecurity.build();
    }
}
