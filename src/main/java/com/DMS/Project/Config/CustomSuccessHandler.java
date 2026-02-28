package com.DMS.Project.Config;

import java.io.IOException;

import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import com.DMS.Project.Entity.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class CustomSuccessHandler implements AuthenticationSuccessHandler {

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
            Authentication authentication) throws IOException, ServletException {
                User user=(User)authentication.getPrincipal();
                String role=user.getRole().name();
                 if(role.equals("ROLE_ADMIN")) {
                    response.sendRedirect("/Admin/dashboard");
                }
                else if(role.equals("ROLE_NEEDY")) {
                    response.sendRedirect("/Needy/dashboard");
                }else if(role.equals("ROLE_USER")){
                    response.sendRedirect("/home");
        }
                else if(role.equals("ROLE_DONOR")) {
                    response.sendRedirect("/Donor/dashboard");
                }
                else {
                    response.sendRedirect("/");
                }
    }
    
}
