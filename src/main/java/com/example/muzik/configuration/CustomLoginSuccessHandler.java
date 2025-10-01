package com.example.muzik.configuration;

import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;
import org.springframework.security.core.Authentication;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.ServletException;
import java.io.IOException;

@Component
public class CustomLoginSuccessHandler implements AuthenticationSuccessHandler {

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException, ServletException {

        boolean isAdmin = authentication.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("Role_Admin"));  // Note the "ROLE_" prefix

        boolean isUser = authentication.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("Role_User"));

        if (isAdmin) {
            response.sendRedirect("/adminDashboard");
        } else if (isUser) {
            response.sendRedirect("/userDashboard");
        }
    }


}
